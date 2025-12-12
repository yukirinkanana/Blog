package com.blog.dto;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class MessageDTO {
    private Integer id;
    private Long userId; // 修复：类型改为Long，与Message.userId一致
    private String userName; // 用户名
    private String content;
    private Boolean isPinned; // ✅ 添加置顶状态字段
    private LocalDateTime createTime;
}
