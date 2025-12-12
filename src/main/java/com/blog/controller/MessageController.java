package com.blog.controller;

import com.blog.dto.MessageDTO;
import com.blog.entity.Message;
import com.blog.entity.User;
import com.blog.service.MessageService;
import com.mybatisflex.core.paginate.Page;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.LocalDateTime;

@Controller
public class MessageController {

    @Autowired
    private MessageService messageService;

    @GetMapping("/message")
    public String messagePage(Model model, HttpSession session) {
        Page<MessageDTO> messagePage = messageService.getMessagePageSorted(1, 100);
        model.addAttribute("messages", messagePage.getRecords());
        return "message";
    }

    @PostMapping("/message/post")
    public String postMessage(@RequestParam String content, HttpSession session, HttpServletRequest request) {
        User user = (User) session.getAttribute("user");
        if (user == null) {
            return "redirect:/login";
        }

        Message message = new Message();
        message.setUserId(user.getId());
        message.setContent(content);
        message.setCreateTime(LocalDateTime.now());
        message.setIsPinned(false);

        messageService.saveMessage(message);

        return "redirect:/message";
    }

    @GetMapping("/message/delete")
    public String deleteMessage(@RequestParam Integer id, HttpSession session) {
        User user = (User) session.getAttribute("user");
        if (user == null) {
            return "redirect:/login";
        }

        Message message = messageService.getMessageById(id);
        if (message != null && message.getUserId().equals(user.getId())) {
            messageService.deleteMessage(id);
        }

        return "redirect:/message";
    }

    @PostMapping("/message/edit")
    public String editMessage(@RequestParam Integer id, @RequestParam String content, HttpSession session) {
        User user = (User) session.getAttribute("user");
        if (user == null) {
            return "redirect:/login";
        }

        Message message = messageService.getMessageById(id);
        if (message != null && message.getUserId().equals(user.getId())) {
            message.setContent(content);
            messageService.updateMessage(message);
        }

        return "redirect:/message";
    }
}
