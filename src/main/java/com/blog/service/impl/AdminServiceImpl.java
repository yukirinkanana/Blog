package com.blog.service.impl;

import com.blog.common.Result;
import com.blog.entity.Admin;
import com.blog.mapper.AdminMapper;
import com.blog.service.AdminService;
import com.mybatisflex.core.query.QueryWrapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import static com.blog.entity.table.AdminTableDef.ADMIN;

@Service
public class AdminServiceImpl implements AdminService {

    @Autowired
    private AdminMapper adminMapper;

    @Override
    public Result<Admin> login(String username, String password) {
        QueryWrapper queryWrapper = QueryWrapper.create()
                .where(ADMIN.USERNAME.eq(username));

        Admin admin = adminMapper.selectOneByQuery(queryWrapper);

        if (admin == null) {
            return Result.error("用户名或密码错误");
        }

        if (!admin.getPassword().equals(password)) {
            return Result.error("用户名或密码错误");
        }

        return Result.success(admin);
    }
}
