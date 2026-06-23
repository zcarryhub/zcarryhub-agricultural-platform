package com.wuanwen.agricultural.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@TableName("message")
public class Message {
    @TableId(type = IdType.AUTO)
    private Long id;
    private Long fromUserId;
    private String fromUserName;
    private String fromUserRole;
    private Long toUserId;
    private String toUserName;
    private String toUserRole;
    private Long relatedId;
    private String relatedType;
    private String content;
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;
    @TableLogic
    private Integer deleted;
}