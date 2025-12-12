package com.blog.controller;

import com.blog.common.Result;
import com.blog.entity.Photo;
import com.blog.mapper.PhotoMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/admin/upload")
public class FileUploadController {

    @Autowired
    private PhotoMapper photoMapper;

    private static final String UPLOAD_DIR = "uploads/";
    private static final long MAX_FILE_SIZE = 10 * 1024 * 1024;

    @PostMapping("/photo")
    public Result<Map<String, Object>> uploadPhoto(@RequestParam("file") MultipartFile file) {
        System.out.println("==== 开始上传相册图片 ====");

        try {
            if (file == null || file.isEmpty()) {
                String error = "未选择文件";
                System.err.println("错误：" + error);
                return Result.error(error);
            }

            String contentType = file.getContentType();
            System.out.println("文件类型：" + contentType);
            System.out.println("文件名：" + file.getOriginalFilename());
            System.out.println("文件大小：" + file.getSize() + " bytes");

            if (contentType == null || !contentType.startsWith("image/")) {
                String error = "只能上传图片文件！当前文件类型：" + contentType;
                System.err.println("错误：" + error);
                return Result.error(error);
            }

            if (file.getSize() > MAX_FILE_SIZE) {
                String error = "文件过大！最大10MB，当前：" + (file.getSize() / 1024 / 1024) + "MB";
                System.err.println("错误：" + error);
                return Result.error(error);
            }

            Long maxId = photoMapper.selectMaxId();
            Long newId = (maxId == null ? 0 : maxId) + 1;
            System.out.println("新照片ID：" + newId);

            String originalFilename = file.getOriginalFilename();
            String extension = ".jpg";
            if (originalFilename != null && originalFilename.contains(".")) {
                extension = originalFilename.substring(originalFilename.lastIndexOf(".")).toLowerCase();
                System.out.println("文件扩展名：" + extension);
            }

            String fileName = newId + extension;
            String filePath = UPLOAD_DIR + fileName;
            System.out.println("保存路径：" + filePath);

            File uploadDir = new File(UPLOAD_DIR);
            if (!uploadDir.exists()) {
                boolean created = uploadDir.mkdirs();
                System.out.println("创建目录：" + (created ? "成功" : "失败"));
                if (!created) {
                    String error = "创建上传目录失败！请检查文件系统权限";
                    System.err.println("错误：" + error);
                    return Result.error(error);
                }
            }

            Path path = Paths.get(filePath);
            System.out.println("开始保存文件...");
            Files.copy(file.getInputStream(), path, StandardCopyOption.REPLACE_EXISTING);
            System.out.println("文件保存成功！");

            long photoCount = photoMapper.selectCountByQuery(com.mybatisflex.core.query.QueryWrapper.create());
            long newNumber = photoCount + 1;

            Photo photo = new Photo();
            photo.setImgUrl("/" + filePath);
            photo.setTitle("相册图片" + newNumber);
            photoMapper.insert(photo);
            System.out.println("数据库记录插入成功，Photo ID：" + photo.getId() + "，序号：" + newNumber);

            Map<String, Object> result = new HashMap<>();
            result.put("id", photo.getId());
            result.put("url", "/" + filePath);
            result.put("title", photo.getTitle());

            System.out.println("==== 上传完成 ====");
            return Result.success(result);

        } catch (IOException e) {
            String error = "文件IO错误：" + e.getMessage();
            System.err.println("==== 上传失败 ====");
            e.printStackTrace();
            return Result.error(error);
        } catch (Exception e) {
            String error = "上传失败：" + e.getMessage();
            System.err.println("==== 上传失败 ====");
            e.printStackTrace();
            return Result.error(error);
        }
    }

    @PostMapping("/image")
    public Result<String> uploadImage(@RequestParam("file") MultipartFile file) {
        System.out.println("==== 开始上传通用图片 ====");

        try {
            if (file == null || file.isEmpty()) {
                return Result.error("未选择文件");
            }

            String contentType = file.getContentType();
            System.out.println("文件类型：" + contentType);
            System.out.println("文件大小：" + file.getSize() + " bytes");

            if (contentType == null || !contentType.startsWith("image/")) {
                return Result.error("只能上传图片文件！");
            }

            if (file.getSize() > MAX_FILE_SIZE) {
                return Result.error("文件过大！最大10MB");
            }

            String originalFilename = file.getOriginalFilename();
            String extension = ".jpg";
            if (originalFilename != null && originalFilename.contains(".")) {
                extension = originalFilename.substring(originalFilename.lastIndexOf(".")).toLowerCase();
            }
            String fileName = System.currentTimeMillis() + extension;
            String filePath = UPLOAD_DIR + fileName;
            System.out.println("保存路径：" + filePath);

            File uploadDir = new File(UPLOAD_DIR);
            if (!uploadDir.exists()) {
                boolean created = uploadDir.mkdirs();
                if (!created) {
                    return Result.error("创建上传目录失败");
                }
            }

            Path path = Paths.get(filePath);
            Files.copy(file.getInputStream(), path, StandardCopyOption.REPLACE_EXISTING);
            System.out.println("文件保存成功！");
            System.out.println("==== 上传完成 ====");

            return Result.success("/" + filePath);
        } catch (IOException e) {
            System.err.println("==== 上传失败 ====");
            e.printStackTrace();
            return Result.error("文件IO错误：" + e.getMessage());
        } catch (Exception e) {
            System.err.println("==== 上传失败 ====");
            e.printStackTrace();
            return Result.error("上传失败：" + e.getMessage());
        }
    }
}
