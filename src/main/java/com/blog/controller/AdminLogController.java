package com.blog.controller;

import com.blog.entity.Log;
import com.blog.mapper.LogMapper;
import com.mybatisflex.core.paginate.Page;
import com.mybatisflex.core.query.QueryWrapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

@Controller
@RequestMapping("/admin/logs")
public class AdminLogController {

    @Autowired
    private LogMapper logMapper;

    @GetMapping("")
    public String list(@RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "asc") String order,
            @RequestParam(required = false) String keyword,
            Model model) {
        int pageSize = 10;

        QueryWrapper wrapper = QueryWrapper.create();

        if (keyword != null && !keyword.trim().isEmpty()) {
            wrapper.and("title LIKE CONCAT('%', ?, '%')", keyword.trim());
        }

        switch (sortBy) {
            case "id":
                if ("asc".equals(order)) {
                    wrapper.orderBy("id", true);
                } else {
                    wrapper.orderBy("id", false);
                }
                break;
            case "title":
                if ("asc".equals(order)) {
                    wrapper.orderBy("title", true);
                } else {
                    wrapper.orderBy("title", false);
                }
                break;
            case "time":
            default:
                if ("asc".equals(order)) {
                    wrapper.orderBy("time", true);
                } else {
                    wrapper.orderBy("time", false);
                }
                break;
        }

        Page<Log> logPage = logMapper.paginate((long) page, (long) pageSize, wrapper);

        model.addAttribute("logs", logPage.getRecords());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", logPage.getTotalPage());
        model.addAttribute("sortBy", sortBy);
        model.addAttribute("order", order);
        model.addAttribute("keyword", keyword);

        return "admin/log";
    }

    @PostMapping("/add")
    public String add(@RequestParam String title, @RequestParam String content) {
        Log log = new Log();

        java.util.List<Log> allLogs = logMapper.selectAll();
        java.util.Set<Long> existingIds = allLogs.stream()
                .map(Log::getId)
                .collect(java.util.stream.Collectors.toSet());
        long newId = 1;
        while (existingIds.contains(newId)) {
            newId++;
        }
        log.setId(newId);

        log.setTitle(title);
        log.setContent(content);
        log.setTime(LocalDateTime.now());
        logMapper.insertWithPk(log);
        return "redirect:/admin/logs";
    }

    @PostMapping("/update")
    public String update(@RequestParam Long id, @RequestParam String title, @RequestParam String content) {
        Log log = new Log();
        log.setId(id);
        log.setTitle(title);
        log.setContent(content);
        log.setTime(LocalDateTime.now());
        logMapper.update(log);
        return "redirect:/admin/logs";
    }

    @PostMapping("/delete/{id}")
    @org.springframework.transaction.annotation.Transactional(rollbackFor = Exception.class)
    public String delete(@PathVariable Long id) {
        logMapper.deleteById(id);

        com.mybatisflex.core.row.Db.updateBySql("UPDATE log SET id = id - 1 WHERE id > ?", id);

        return "redirect:/admin/logs";
    }
}
