package com.blog.controller;

import com.blog.common.Result;
import com.blog.entity.Photo;
import com.blog.mapper.PhotoMapper;
import com.mybatisflex.core.paginate.Page;
import com.mybatisflex.core.query.QueryWrapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/admin/photos")
public class AdminPhotoController {

    @Autowired
    private PhotoMapper photoMapper;

    @Autowired
    private com.blog.service.FileService fileService;

    @GetMapping("")
    public String list(@RequestParam(defaultValue = "1") int page, Model model) {
        int pageSize = 12;

        QueryWrapper wrapper = QueryWrapper.create();
        Page<Photo> photoPage = photoMapper.paginate((long) page, (long) pageSize, wrapper);

        model.addAttribute("photos", photoPage.getRecords());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", photoPage.getTotalPage());

        return "admin/photo";
    }

    @GetMapping("/all")
    @ResponseBody
    public Result<List<Photo>> getAllPhotos() {
        List<Photo> photos = photoMapper.selectAll();
        return Result.success(photos);
    }

    @PostMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        Photo photo = photoMapper.selectOneById(id);

        if (photo != null) {
            String filePath = photo.getImgUrl();
            if (filePath != null && !filePath.isEmpty()) {
                boolean deleted = fileService.deleteFile(filePath);
                if (deleted) {
                    System.out.println("照片文件删除成功: " + filePath);
                } else {
                    System.err.println("照片文件删除失败: " + filePath);
                }
            }

            photoMapper.deleteById(id);
        }

        return "redirect:/admin/photos";
    }
}
