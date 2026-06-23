package com.wuanwen.agricultural.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

@Data
@TableName("system_setting")
public class SystemSetting {
    @TableId(type = IdType.AUTO)
    private Long id;
    private String platformName;
    private String adminPassword;
    @TableLogic
    private Integer deleted;
}