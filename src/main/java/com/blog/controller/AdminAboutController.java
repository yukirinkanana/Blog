package com.blog.controller;

import com.blog.entity.About;
import com.blog.entity.TechStack;
import com.blog.service.AboutService;
import com.blog.service.TechStackService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@Controller
@RequestMapping("/admin/about")
public class AdminAboutController {

    @Autowired
    private AboutService aboutService;

    @Autowired
    private TechStackService techStackService;

    @Autowired
    private com.blog.mapper.AboutMapper aboutMapper;

    @Autowired
    private com.blog.service.FileService fileService;

    @GetMapping("")
    public String manage(Model model) {
        About about = aboutService.getAboutInfo();
        model.addAttribute("about", about);
        model.addAttribute("techStacks", techStackService.listAll());
        return "admin/about";
    }

    @PostMapping("/update")
    public String update(@RequestParam Long id,
            @RequestParam String avatarPath,
            @RequestParam String name,
            @RequestParam String title,
            @RequestParam String years,
            @RequestParam String projects,
            @RequestParam String intro,
            @RequestParam String email,
            @RequestParam String homePhotoIds,
            @RequestParam(required = false) String projectName,
            @RequestParam(required = false) String projectRole,
            @RequestParam(required = false) String projectDesc) {

        About oldAbout = aboutMapper.selectOneById(id);
        if (oldAbout != null && oldAbout.getAvatarPath() != null) {
            String oldAvatarPath = oldAbout.getAvatarPath();
            if (!oldAvatarPath.equals(avatarPath)) {
                boolean deleted = fileService.deleteFile(oldAvatarPath);
                if (deleted) {
                    System.out.println("旧头像删除成功: " + oldAvatarPath);
                } else {
                    System.err.println("旧头像删除失败: " + oldAvatarPath);
                }
            }
        }

        About about = new About();
        about.setId(id);
        about.setAvatarPath(avatarPath);
        about.setName(name);
        about.setTitle(title);
        about.setYears(years);
        about.setProjects(projects);
        about.setIntro(intro);
        about.setEmail(email);
        about.setHomePhotoIds(homePhotoIds);
        about.setProjectName(projectName);
        about.setProjectRole(projectRole);
        about.setProjectDesc(projectDesc);

        aboutMapper.update(about);
        return "redirect:/admin/about?success=true";
    }

    @PostMapping("/tech/add")
    @ResponseBody
    public Map<String, Object> addTech(@RequestParam String name) {
        Map<String, Object> result = new HashMap<>();
        try {
            TechStack techStack = new TechStack();
            techStack.setName(name);
            techStackService.add(techStack);
            result.put("code", 200);
            result.put("message", "添加成功");
        } catch (Exception e) {
            result.put("code", 500);
            result.put("message", "添加失败: " + e.getMessage());
        }
        return result;
    }

    @PostMapping("/tech/update")
    @ResponseBody
    public Map<String, Object> updateTech(@RequestParam Long id, @RequestParam String name) {
        Map<String, Object> result = new HashMap<>();
        try {
            TechStack techStack = new TechStack();
            techStack.setId(id);
            techStack.setName(name);
            techStackService.update(techStack);
            result.put("code", 200);
            result.put("message", "更新成功");
        } catch (Exception e) {
            result.put("code", 500);
            result.put("message", "更新失败: " + e.getMessage());
        }
        return result;
    }

    @PostMapping("/tech/delete")
    @ResponseBody
    public Map<String, Object> deleteTech(@RequestParam Long id) {
        Map<String, Object> result = new HashMap<>();
        try {
            techStackService.delete(id);
            result.put("code", 200);
            result.put("message", "删除成功");
        } catch (Exception e) {
            result.put("code", 500);
            result.put("message", "删除失败: " + e.getMessage());
        }
        return result;
    }

    @GetMapping("/tech/list")
    @ResponseBody
    public Map<String, Object> listTech() {
        Map<String, Object> result = new HashMap<>();
        result.put("code", 200);
        result.put("data", techStackService.listAll());
        return result;
    }
}
