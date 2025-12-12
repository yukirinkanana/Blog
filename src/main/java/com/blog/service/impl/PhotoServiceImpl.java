package com.blog.service.impl;

import com.blog.entity.Photo;
import com.blog.mapper.PhotoMapper;
import com.blog.service.PhotoService;
import com.mybatisflex.core.query.QueryWrapper;
import com.mybatisflex.core.paginate.Page;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PhotoServiceImpl implements PhotoService {

    @Autowired
    private PhotoMapper photoMapper;

    @Override
    public List<Photo> getAll() {
        return photoMapper.selectAll();
    }

    @Override
    public Page<Photo> getPage(int pageNumber, int pageSize) {
        return photoMapper.paginate(pageNumber, pageSize, QueryWrapper.create());
    }

    @Override
    public Photo getById(Long id) {
        return photoMapper.selectOneById(id);
    }

    @Override
    public long count() {
        return photoMapper.selectCountByQuery(QueryWrapper.create());
    }
}
