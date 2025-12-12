package com.blog.controller;

import com.blog.entity.User;
import com.mybatisflex.core.paginate.Page;
import com.mybatisflex.core.query.QueryWrapper;
import org.springframework.beans.factory.annotation.*;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import com.blog.common.Result;

@Controller
@RequestMapping("/admin/users")
public class AdminUserController {

    @Autowired
    private com.blog.mapper.UserMapper userMapper;

    @Autowired
    private com.blog.service.UserService userService;

    @GetMapping("")
    public String list(@RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "asc") String order,
            @RequestParam(required = false) String keyword,
            Model model) {
        int pageSize = 10;

        QueryWrapper wrapper = QueryWrapper.create();

        if (keyword != null && !keyword.trim().isEmpty()) {
            wrapper.and("username LIKE CONCAT('%', ?, '%')", keyword.trim());
        }

        switch (sortBy) {
            case "id":
                wrapper.orderBy("id", "asc".equals(order));
                break;
            case "username":
                wrapper.orderBy("username", "asc".equals(order));
                break;
            case "create_time":
            default:
                wrapper.orderBy("create_time", "asc".equals(order));
                break;
        }

        Page<User> userPage = userMapper.paginate((long) page, (long) pageSize, wrapper);

        model.addAttribute("users", userPage.getRecords());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", userPage.getTotalPage());
        model.addAttribute("sortBy", sortBy);
        model.addAttribute("order", order);
        model.addAttribute("keyword", keyword);

        return "admin/user";
    }

    @PostMapping("/add")
    public String add(@RequestParam String username, @RequestParam String password) {
        Result<?> result = userService.register(username, password);
        if (result.getCode() == 200) {
            return "redirect:/admin/users";
        } else {
            return "redirect:/admin/users?error=" + result.getMessage();
        }
    }

    @PostMapping("/delete/{id}")
    @org.springframework.transaction.annotation.Transactional(rollbackFor = Exception.class)
    public String delete(@PathVariable Long id) {
        System.out.println("Processing delete request for User ID: " + id);

        try {
            int rows = userMapper.deleteById(id);
            System.out.println("User deleted rows: " + rows);

            com.mybatisflex.core.row.Db.updateBySql("UPDATE message SET user_id = user_id - 1 WHERE user_id > ?", id);

            com.mybatisflex.core.row.Db.updateBySql("UPDATE user SET id = id - 1 WHERE id > ?", id);

            return "redirect:/admin/users";
        } catch (Throwable e) {
            e.printStackTrace();
            System.err.println("Delete failed: " + e.getMessage());
            return "redirect:/admin/users?error="
                    + java.net.URLEncoder.encode(e.getMessage(), java.nio.charset.StandardCharsets.UTF_8);
        }
    }

    @PostMapping("/updatePassword/{id}")
    public String updatePassword(@PathVariable Long id, @RequestParam String newPassword) {
        com.blog.common.Result<Void> result = userService.updatePassword(id, newPassword);

        if (result.getCode() == 200) {
            return "redirect:/admin/users?success=true";
        } else {
            return "redirect:/admin/users?error=" + result.getMessage();
        }
    }
}
