package com.wuanwen.agricultural.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.wuanwen.agricultural.entity.Message;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface MessageMapper extends BaseMapper<Message> {
}