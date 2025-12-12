package com.blog.service;

import com.blog.entity.Log;
import com.mybatisflex.core.paginate.Page;

import java.util.List;

public interface LogService {

    Page<Log> page(int pageNumber, int pageSize);

    List<Log> getLatest(int limit);

    Log getById(Long id);

    Page<Log> search(String keyword, int pageNumber, int pageSize);

    long count();

}
