package com.blog.entity;

import com.mybatisflex.annotation.Id;
import com.mybatisflex.annotation.KeyType;
import com.mybatisflex.annotation.Table;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

@Data
@Table("about")
public class About implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id(keyType = KeyType.Auto)
    private Long id;

    private String avatarPath;

    private String name;

    private String title;

    private String years;

    private String projects;

    private String intro;

    private String email;

    private String homePhotoIds;

    private LocalDateTime createTime;

    private LocalDateTime updateTime;

    private String projectName;

    private String projectRole;

    private String projectDesc;

}
