package com.blog.service;

import com.blog.entity.TechStack;
import java.util.List;

public interface TechStackService {

    List<TechStack> listAll();

    void add(TechStack techStack);

    void update(TechStack techStack);

    void delete(Long id);

}
