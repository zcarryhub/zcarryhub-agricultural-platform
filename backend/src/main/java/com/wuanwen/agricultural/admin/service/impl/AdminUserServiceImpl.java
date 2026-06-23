package com.wuanwen.agricultural.admin.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.wuanwen.agricultural.admin.service.AdminUserService;
import com.wuanwen.agricultural.entity.User;
import com.wuanwen.agricultural.mapper.UserMapper;
import org.springframework.stereotype.Service;

@Service
public class AdminUserServiceImpl extends ServiceImpl<UserMapper, User> implements AdminUserService {
}