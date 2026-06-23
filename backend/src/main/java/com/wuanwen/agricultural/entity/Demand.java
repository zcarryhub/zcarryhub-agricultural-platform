package com.wuanwen.agricultural.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@TableName("demand")
public class Demand {
    @TableId(type = IdType.AUTO)
    private Long id;
    private Long userId;
    private Long varietyId;
    private String varietyName;
    private BigDecimal quantity;
    private BigDecimal expectedPrice;
    private String deliveryAddress;
    private LocalDate deliveryTime;
    private String remarks;
    private String status;
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;
    @TableLogic
    private Integer deleted;
}