package com.blog.controller;

import com.blog.common.Result;
import com.blog.entity.Admin;
import com.blog.service.AdminService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private AdminService adminService;

    @Autowired
    private com.blog.service.UserService userService;
    @Autowired
    private com.blog.service.LogService logService;
    @Autowired
    private com.blog.service.MessageService messageService;
    @Autowired
    private com.blog.service.PhotoService photoService;

    @GetMapping("/login")
    public String login() {
        return "admin/login";
    }

    @PostMapping("/doLogin")
    public String doLogin(@RequestParam String username,
            @RequestParam String password,
            HttpSession session,
            Model model) {
        Result<Admin> result = adminService.login(username, password);

        if (result.getCode() == 200) {
            session.setAttribute("admin", result.getData());
            return "redirect:/admin/index";
        } else {
            model.addAttribute("error", result.getMessage());
            return "admin/login";
        }
    }

    @GetMapping("/index")
    public String index(HttpSession session, Model model) {
        Admin admin = (Admin) session.getAttribute("admin");
        model.addAttribute("admin", admin);

        model.addAttribute("userCount", userService.count());
        model.addAttribute("logCount", logService.count());
        model.addAttribute("messageCount", messageService.count());
        model.addAttribute("photoCount", photoService.count());
        model.addAttribute("javaVersion", System.getProperty("java.version"));
        model.addAttribute("osName", System.getProperty("os.name"));
        model.addAttribute("serverTime", java.time.LocalDateTime.now());

        return "admin/index";
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/admin/login";
    }
}
