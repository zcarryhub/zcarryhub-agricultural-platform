package com.wuanwen.agricultural;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.wuanwen.agricultural.common.LoginRequest;
import com.wuanwen.agricultural.common.Result;
import com.wuanwen.agricultural.entity.User;
import com.wuanwen.agricultural.mapper.UserMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class LoginController {

    @Autowired
    private UserMapper userMapper;

    @PostMapping("/login")
    public Result<Map<String, Object>> login(@RequestBody LoginRequest request) {
        QueryWrapper<User> wrapper = new QueryWrapper<>();
        wrapper.eq("account", request.getAccount())
                .eq("password", request.getPassword())
                .eq("role", request.getRole());
        User user = userMapper.selectOne(wrapper);
        if (user == null) {
            return Result.error("账号、密码或角色不匹配");
        }
        if (user.getStatus() == 0) {
            return Result.error("账号已被禁用");
        }
        Map<String, Object> data = new HashMap<>();
        data.put("id", user.getId());
        data.put("account", user.getAccount());
        data.put("name", user.getName());
        data.put("role", user.getRole());
        data.put("phone", user.getPhone());
        data.put("region", user.getRegion());
        return Result.success(data);
    }
}