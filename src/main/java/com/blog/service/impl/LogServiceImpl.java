package com.blog.service.impl;

import com.blog.entity.Log;
import com.blog.mapper.LogMapper;
import com.blog.service.LogService;
import com.mybatisflex.core.paginate.Page;
import com.mybatisflex.core.query.QueryWrapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

import static com.blog.entity.table.LogTableDef.LOG;

@Service
public class LogServiceImpl implements LogService {

    @Autowired
    private LogMapper logMapper;

    @Override
    public Page<Log> page(int pageNumber, int pageSize) {
        Page<Log> page = new Page<>(pageNumber, pageSize);

        QueryWrapper queryWrapper = QueryWrapper.create()
                .orderBy(LOG.TIME, false);

        return logMapper.paginate(page, queryWrapper);
    }

    @Override
    public List<Log> getLatest(int limit) {
        QueryWrapper queryWrapper = QueryWrapper.create()
                .orderBy(LOG.TIME, false)
                .limit(limit);

        return logMapper.selectListByQuery(queryWrapper);
    }

    @Override
    public Log getById(Long id) {
        return logMapper.selectOneById(id);
    }

    @Override
    public Page<Log> search(String keyword, int pageNumber, int pageSize) {
        Page<Log> page = new Page<>(pageNumber, pageSize);

        QueryWrapper queryWrapper = QueryWrapper.create()
                .where(LOG.TITLE.like(keyword))
                .or(LOG.CONTENT.like(keyword))
                .orderBy(LOG.TIME, false);

        return logMapper.paginate(page, queryWrapper);
    }

    @Override
    public long count() {
        return logMapper.selectCountByQuery(QueryWrapper.create());
    }
}
