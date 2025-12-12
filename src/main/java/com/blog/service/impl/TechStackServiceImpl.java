package com.blog.service.impl;

import com.blog.entity.TechStack;
import com.blog.mapper.TechStackMapper;
import com.blog.service.TechStackService;
import com.mybatisflex.core.query.QueryWrapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

import static com.blog.entity.table.TechStackTableDef.TECH_STACK;

@Service
public class TechStackServiceImpl implements TechStackService {

    @Autowired
    private TechStackMapper techStackMapper;

    @Override
    public List<TechStack> listAll() {
        QueryWrapper query = QueryWrapper.create()
                .orderBy(TECH_STACK.SORT_ORDER.asc());
        return techStackMapper.selectListByQuery(query);
    }

    @Override
    public void add(TechStack techStack) {
        QueryWrapper query = QueryWrapper.create()
                .orderBy(TECH_STACK.SORT_ORDER.desc())
                .limit(1);
        TechStack last = techStackMapper.selectOneByQuery(query);
        int nextOrder = (last != null && last.getSortOrder() != null) ? last.getSortOrder() + 1 : 1;
        techStack.setSortOrder(nextOrder);
        techStackMapper.insert(techStack);
    }

    @Override
    public void update(TechStack techStack) {
        techStackMapper.update(techStack);
    }

    @Override
    public void delete(Long id) {
        techStackMapper.deleteById(id);
    }

}
