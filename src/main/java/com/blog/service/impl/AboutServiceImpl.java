package com.blog.service.impl;

import com.blog.entity.About;
import com.blog.mapper.AboutMapper;
import com.blog.service.AboutService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AboutServiceImpl implements AboutService {

    @Autowired
    private AboutMapper aboutMapper;

    @Override
    public About getAboutInfo() {
        return aboutMapper.selectOneById(1L);
    }

}
