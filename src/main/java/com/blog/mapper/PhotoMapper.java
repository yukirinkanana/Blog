package com.blog.mapper;

import com.blog.entity.Photo;
import com.mybatisflex.core.BaseMapper;

public interface PhotoMapper extends BaseMapper<Photo> {

    @org.apache.ibatis.annotations.Select("SELECT MAX(id) FROM photos")
    Long selectMaxId();
}
