package com.blog.service;

import com.blog.common.Result;
import com.blog.entity.User;

public interface UserService {

    Result<Void> register(String username, String password);

    Result<User> login(String username, String password);

    Result<Void> updatePassword(Long userId, String newPassword);

    long count();

}
