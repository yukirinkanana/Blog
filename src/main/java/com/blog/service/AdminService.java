package com.blog.service;

import com.blog.common.Result;
import com.blog.entity.Admin;

public interface AdminService {

    Result<Admin> login(String username, String password);
}
