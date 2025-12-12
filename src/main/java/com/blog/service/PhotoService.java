package com.blog.service;

import com.blog.entity.Photo;
import com.mybatisflex.core.paginate.Page;
import java.util.List;

public interface PhotoService {

    List<Photo> getAll();

    Page<Photo> getPage(int pageNumber, int pageSize);

    Photo getById(Long id);

    long count();

}
