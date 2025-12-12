package com.blog.service.impl;

import com.blog.common.Result;
import com.blog.entity.User;
import com.blog.mapper.UserMapper;
import com.blog.service.UserService;
import com.mybatisflex.core.query.QueryWrapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import static com.blog.entity.table.UserTableDef.USER;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserMapper userMapper;

    @Autowired
    private com.blog.mapper.AdminMapper adminMapper;

    @Override
    public Result<Void> register(String username, String password) {
        if ("admin".equalsIgnoreCase(username)) {
            return Result.error("该用户已存在");
        }

        QueryWrapper queryWrapper = QueryWrapper.create()
                .where(USER.USERNAME.eq(username));

        User existUser = userMapper.selectOneByQuery(queryWrapper);
        if (existUser != null) {
            return Result.error("用户名已存在");
        }

        User user = new User();

        java.util.List<User> allUsers = userMapper.selectAll();
        java.util.Set<Long> existingIds = allUsers.stream()
                .map(User::getId)
                .collect(java.util.stream.Collectors.toSet());
        long newId = 1;
        while (existingIds.contains(newId)) {
            newId++;
        }
        user.setId(newId);

        user.setUsername(username);
        user.setPassword(password);
        user.setCreateTime(java.time.LocalDateTime.now());
        int rows = userMapper.insertWithPk(user);
        if (rows > 0) {
            return Result.success();
        } else {
            return Result.error("注册失败");
        }
    }

    @Override
    public Result<User> login(String username, String password) {
        QueryWrapper queryWrapper = QueryWrapper.create()
                .where(USER.USERNAME.eq(username));

        User user = userMapper.selectOneByQuery(queryWrapper);

        if (user == null && "admin".equalsIgnoreCase(username)) {
            try {
                com.blog.entity.Admin admin = adminMapper.selectOneByQuery(
                        QueryWrapper.create().where(
                                com.blog.entity.table.AdminTableDef.ADMIN.USERNAME.eq(username)));

                if (admin != null && password.equals(admin.getPassword())) {
                    user = new User();
                    user.setId(0L);
                    user.setUsername(admin.getUsername());
                    user.setPassword(admin.getPassword());
                    user.setCreateTime(admin.getCreateTime());
                    return Result.success(user);
                }
            } catch (Exception e) {
                System.err.println("查询admin表失败: " + e.getMessage());
            }
        }

        if (user == null) {
            return Result.error("用户名不存在");
        }

        if (!password.equals(user.getPassword())) {
            return Result.error("密码错误");
        }

        return Result.success(user);
    }

    @Override
    public Result<Void> updatePassword(Long userId, String newPassword) {
        if (userId == null) {
            return Result.error("用户ID不能为空");
        }

        if (newPassword == null || newPassword.trim().isEmpty()) {
            return Result.error("新密码不能为空");
        }

        User user = userMapper.selectOneById(userId);
        if (user == null) {
            return Result.error("用户不存在");
        }

        user.setPassword(newPassword);
        int rows = userMapper.update(user);

        if (rows > 0) {
            return Result.success();
        } else {
            return Result.error("密码修改失败");
        }
    }

    @Override
    public long count() {
        return userMapper.selectCountByQuery(QueryWrapper.create());
    }

}
