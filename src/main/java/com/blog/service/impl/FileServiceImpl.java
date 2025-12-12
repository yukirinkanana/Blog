package com.blog.service.impl;

import com.blog.service.FileService;
import org.springframework.stereotype.Service;

import java.io.File;
import java.nio.file.Path;
import java.nio.file.Paths;

@Service
public class FileServiceImpl implements FileService {

    @Override
    public boolean deleteFile(String filePath) {
        if (filePath == null || filePath.trim().isEmpty()) {
            System.out.println("文件路径为空,跳过删除");
            return false;
        }

        try {
            String cleanPath = filePath.startsWith("/") ? filePath.substring(1) : filePath;

            Path path = Paths.get(cleanPath);
            File file = path.toFile();

            if (!file.exists()) {
                System.out.println("文件不存在,跳过删除: " + cleanPath);
                return false;
            }

            boolean deleted = file.delete();
            if (deleted) {
                System.out.println("文件删除成功: " + cleanPath);
            } else {
                System.err.println("文件删除失败: " + cleanPath);
            }
            return deleted;

        } catch (Exception e) {
            System.err.println("删除文件时发生错误: " + filePath);
            e.printStackTrace();
            return false;
        }
    }
}
