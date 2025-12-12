package com.blog.controller;

import com.blog.entity.Admin;
import com.blog.entity.Message;
import com.blog.mapper.MessageMapper;
import com.mybatisflex.core.paginate.Page;
import com.mybatisflex.core.query.QueryWrapper;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import static com.blog.entity.table.MessageTableDef.MESSAGE;

@Controller
@RequestMapping("/admin/messages")
public class AdminMessageController {

    @Autowired
    private MessageMapper messageMapper;

    @GetMapping("")
    public String list(@RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "asc") String order,
            @RequestParam(required = false) String keyword,
            Model model) {
        int pageSize = 15;

        QueryWrapper wrapper = QueryWrapper.create();

        if (keyword != null && !keyword.trim().isEmpty()) {
            wrapper.and("content LIKE CONCAT('%', ?, '%')", keyword.trim());
        }

        wrapper.orderBy(MESSAGE.IS_PINNED.desc());

        switch (sortBy) {
            case "id":
                wrapper.orderBy(MESSAGE.ID, "asc".equals(order));
                break;
            case "content":
                wrapper.orderBy(MESSAGE.CONTENT, "asc".equals(order));
                break;
            case "create_time":
            default:
                wrapper.orderBy(MESSAGE.CREATE_TIME, "asc".equals(order));
                break;
        }

        Page<Message> messagePage = messageMapper.paginate((long) page, (long) pageSize, wrapper);

        model.addAttribute("messages", messagePage.getRecords());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", messagePage.getTotalPage());
        model.addAttribute("sortBy", sortBy);
        model.addAttribute("order", order);
        model.addAttribute("keyword", keyword);

        return "admin/message";
    }

    @PostMapping("/delete/{id}")
    @org.springframework.transaction.annotation.Transactional(rollbackFor = Exception.class)
    public String delete(@PathVariable Long id) {
        messageMapper.deleteById(id);

        com.mybatisflex.core.row.Db.updateBySql("UPDATE message SET id = id - 1 WHERE id > ?", id);

        return "redirect:/admin/messages";
    }

    @PostMapping("/pin/{id}")
    public String pinMessage(@PathVariable Integer id) {
        try {
            QueryWrapper queryAll = QueryWrapper.create();
            for (Message msg : messageMapper.selectListByQuery(queryAll)) {
                if (msg.getIsPinned() != null && msg.getIsPinned()) {
                    msg.setIsPinned(false);
                    messageMapper.update(msg);
                }
            }

            Message message = messageMapper.selectOneById(id);
            if (message != null) {
                message.setIsPinned(true);
                messageMapper.update(message);
            }

            return "redirect:/admin/messages";
        } catch (Exception e) {
            e.printStackTrace();
            System.err.println("置顶留言失败：" + e.getMessage());
            return "redirect:/admin/messages?error=pin_failed";
        }
    }

    @PostMapping("/unpin/{id}")
    public String unpinMessage(@PathVariable Integer id) {
        try {
            Message message = messageMapper.selectOneById(id);
            if (message != null) {
                message.setIsPinned(false);
                messageMapper.update(message);
            }
            return "redirect:/admin/messages";
        } catch (Exception e) {
            e.printStackTrace();
            System.err.println("取消置顶失败：" + e.getMessage());
            return "redirect:/admin/messages?error=unpin_failed";
        }
    }

    @PostMapping("/post")
    public String postMessage(@RequestParam String content, HttpSession session) {
        try {
            Admin admin = (Admin) session.getAttribute("admin");
            if (admin == null) {
                return "redirect:/admin/login";
            }

            Message message = new Message();

            java.util.List<Message> allMessages = messageMapper.selectAll();
            java.util.Set<Integer> existingIds = allMessages.stream()
                    .map(Message::getId)
                    .collect(java.util.stream.Collectors.toSet());
            int newId = 1;
            while (existingIds.contains(newId)) {
                newId++;
            }
            message.setId(newId);

            message.setUserId(0L);
            message.setContent(content);
            message.setIsPinned(false);
            message.setCreateTime(java.time.LocalDateTime.now());
            messageMapper.insertWithPk(message);

            return "redirect:/admin/messages";
        } catch (Exception e) {
            e.printStackTrace();
            System.err.println("发布留言失败：" + e.getMessage());
            return "redirect:/admin/messages?error=post_failed";
        }
    }
}
