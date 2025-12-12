package com.blog.controller;

import com.blog.common.Result;
import com.blog.entity.Log;
import com.blog.entity.User;
import com.blog.entity.Photo;
import com.blog.service.LogService;
import com.blog.service.UserService;
import com.blog.service.PhotoService;
import com.mybatisflex.core.paginate.Page;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import jakarta.servlet.http.HttpSession;

import java.util.ArrayList;
import java.util.List;

@Controller
public class IndexController {

    @Autowired
    private UserService userService;

    @Autowired
    private LogService logService;

    @Autowired
    private PhotoService photoService;

    @Autowired
    private com.blog.service.AboutService aboutService;

    @Autowired
    private com.blog.service.TechStackService techStackService;

    @GetMapping("/")
    public String index() {
        return "redirect:/login";
    }

    @GetMapping("/login")
    public String login() {
        return "login";
    }

    @PostMapping("/login")
    public String doLogin(@RequestParam String username,
            @RequestParam String password,
            HttpSession session,
            Model model) {
        Result<User> result = userService.login(username, password);

        if (result.getCode() == 200) {
            session.setAttribute("user", result.getData());
            return "redirect:/index";
        } else {
            model.addAttribute("error", result.getMessage());
            return "login";
        }
    }

    @GetMapping("/register")
    public String register() {
        return "register";
    }

    @PostMapping("/register")
    public String doRegister(@RequestParam String username,
            @RequestParam String password,
            Model model) {
        Result<Void> result = userService.register(username, password);

        if (result.getCode() == 200) {
            model.addAttribute("success", "注册成功，请登录");
            return "login";
        } else {
            model.addAttribute("error", result.getMessage());
            return "register";
        }
    }

    @GetMapping("/index")
    public String home(HttpSession session, Model model) {
        User user = (User) session.getAttribute("user");
        model.addAttribute("user", user);

        List<Log> latestLogs = logService.getLatest(5);
        model.addAttribute("latestLogs", latestLogs);

        com.blog.entity.About about = aboutService.getAboutInfo();
        model.addAttribute("about", about);

        List<Photo> homePhotos = new ArrayList<>();
        String photoIdsStr = "1,2,3";

        if (about != null && about.getHomePhotoIds() != null && !about.getHomePhotoIds().isEmpty()) {
            photoIdsStr = about.getHomePhotoIds();
        }

        String[] photoIds = photoIdsStr.split(",");
        for (String idStr : photoIds) {
            try {
                Long photoId = Long.parseLong(idStr.trim());
                Photo photo = photoService.getById(photoId);
                if (photo != null) {
                    homePhotos.add(photo);
                }
            } catch (NumberFormatException e) {
            }
        }
        model.addAttribute("homePhotos", homePhotos);

        return "index";
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login";
    }

    @GetMapping("/log")
    public String log(@RequestParam(defaultValue = "1") int page,
            @RequestParam(required = false) String keyword,
            Model model) {
        int pageSize = 10;

        Page<Log> logPage;

        if (keyword != null && !keyword.trim().isEmpty()) {
            logPage = logService.search(keyword.trim(), page, pageSize);
            model.addAttribute("keyword", keyword.trim());
        } else {
            logPage = logService.page(page, pageSize);
        }

        model.addAttribute("logs", logPage.getRecords());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", logPage.getTotalPage());

        List<Integer> pageNumbers = calculatePageNumbers(page, (int) logPage.getTotalPage());
        model.addAttribute("pageNumbers", pageNumbers);

        model.addAttribute("showLeftEllipsis", page > 3 && logPage.getTotalPage() > 5);
        model.addAttribute("showRightEllipsis",
                page <= (logPage.getTotalPage() - 3) && logPage.getTotalPage() > 5);

        return "log";
    }

    private List<Integer> calculatePageNumbers(int currentPage, int totalPages) {
        List<Integer> pageNumbers = new ArrayList<>();

        if (totalPages <= 5) {
            for (int i = 1; i <= totalPages; i++) {
                pageNumbers.add(i);
            }
        } else {
            if (currentPage <= 3) {
                for (int i = 1; i <= 4; i++) {
                    pageNumbers.add(i);
                }
            } else if (currentPage >= totalPages - 2) {
                for (int i = totalPages - 4; i <= totalPages; i++) {
                    pageNumbers.add(i);
                }
            } else {
                for (int i = currentPage; i <= currentPage + 3 && i <= totalPages; i++) {
                    pageNumbers.add(i);
                }
            }
        }

        return pageNumbers;
    }

    @GetMapping("/log/detail")
    public String logDetail(@RequestParam Long id,
            @RequestParam(required = false) Integer fromPage,
            Model model) {
        Log log = logService.getById(id);

        if (log == null) {
            return "redirect:/log";
        }

        model.addAttribute("log", log);
        model.addAttribute("fromPage", fromPage);
        return "log_detail";
    }

    @GetMapping("/about")
    public String about(Model model) {
        com.blog.entity.About about = aboutService.getAboutInfo();
        model.addAttribute("about", about);
        model.addAttribute("techStacks", techStackService.listAll());
        return "about";
    }

    @GetMapping("/photo")
    public String photo(@RequestParam(defaultValue = "1") int page, Model model) {
        int pageSize = 6;

        Page<Photo> photoPage = photoService.getPage(page, pageSize);

        model.addAttribute("photos", photoPage.getRecords());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", photoPage.getTotalPage());

        List<Integer> pageNumbers = calculatePageNumbers(page, (int) photoPage.getTotalPage());
        model.addAttribute("pageNumbers", pageNumbers);

        model.addAttribute("showLeftEllipsis", page > 3 && photoPage.getTotalPage() > 5);
        model.addAttribute("showRightEllipsis",
                page <= (photoPage.getTotalPage() - 3) && photoPage.getTotalPage() > 5);

        return "photo";
    }

}
