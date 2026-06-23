package com.wuanwen.agricultural.farmer.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.wuanwen.agricultural.common.Result;
import com.wuanwen.agricultural.entity.*;
import com.wuanwen.agricultural.farmer.service.FarmerSupplyService;
import com.wuanwen.agricultural.mapper.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/farmer")
public class FarmerController {

    @Autowired
    private FarmerSupplyService supplyService;
    @Autowired
    private SupplyMapper supplyMapper;
    @Autowired
    private DemandMapper demandMapper;
    @Autowired
    private MessageMapper messageMapper;
    @Autowired
    private UserMapper userMapper;
    @Autowired
    private VarietyMapper varietyMapper;

    // ===== 个人首页 =====
    @GetMapping("/dashboard/{userId}")
    public Result<Map<String, Object>> dashboard(@PathVariable Long userId) {
        Map<String, Object> data = new HashMap<>();
        data.put("mySupply", supplyMapper.selectCount(new QueryWrapper<Supply>().eq("user_id", userId)));
        data.put("pendingReview", supplyMapper.selectCount(new QueryWrapper<Supply>().eq("user_id", userId).eq("status", "pending")));
        // 已成交用已上架数模拟（毕设简化）
        data.put("completed", supplyMapper.selectCount(new QueryWrapper<Supply>().eq("user_id", userId).eq("status", "listed")));
        return Result.success(data);
    }

    // ===== 发布供应 =====
    @PostMapping("/supply/publish")
    public Result<Void> publishSupply(@RequestBody Supply supply) {
        supply.setStatus("pending");
        // 根据品种ID查品种名称
        Variety variety = varietyMapper.selectById(supply.getVarietyId());
        if (variety != null) {
            supply.setVarietyName(variety.getName());
        }
        supplyMapper.insert(supply);
        return Result.success();
    }

    // ===== 我的供应 =====
    @GetMapping("/supply/list/{userId}")
    public Result<Page<Supply>> mySupply(@PathVariable Long userId,
                                          @RequestParam(defaultValue = "1") Integer page,
                                          @RequestParam(defaultValue = "10") Integer size) {
        Page<Supply> supplyPage = new Page<>(page, size);
        supplyMapper.selectPage(supplyPage, new QueryWrapper<Supply>().eq("user_id", userId).orderByDesc("create_time"));
        return Result.success(supplyPage);
    }

    @PostMapping("/supply/edit")
    public Result<Void> editSupply(@RequestBody Supply supply) {
        supplyMapper.updateById(supply);
        return Result.success();
    }

    @PostMapping("/supply/unlist/{id}")
    public Result<Void> unlistSupply(@PathVariable Long id) {
        Supply supply = supplyMapper.selectById(id);
        supply.setStatus("unlisted");
        supplyMapper.updateById(supply);
        return Result.success();
    }

    // ===== 推荐需求 =====
    @GetMapping("/recommend/demand/{userId}")
    public Result<Page<Demand>> recommendDemand(@PathVariable Long userId,
                                                  @RequestParam(defaultValue = "1") Integer page,
                                                  @RequestParam(defaultValue = "10") Integer size) {
        // 获取农户已上架供应的品种列表
        java.util.List<Long> myVarietyIds = new java.util.ArrayList<>();
        supplyMapper.selectList(new QueryWrapper<Supply>().eq("user_id", userId).eq("status", "listed"))
                .forEach(s -> myVarietyIds.add(s.getVarietyId()));
        Page<Demand> demandPage = new Page<>(page, size);
        if (myVarietyIds.isEmpty()) {
            demandPage.setRecords(new java.util.ArrayList<>());
            demandPage.setTotal(0);
        } else {
            demandMapper.selectPage(demandPage, new QueryWrapper<Demand>()
                    .eq("status", "active")
                    .in("variety_id", myVarietyIds)
                    .orderByDesc("create_time"));
        }
        return Result.success(demandPage);
    }

    // ===== 留言管理 =====
    @GetMapping("/message/list/{userId}")
    public Result<java.util.List<Message>> messageList(@PathVariable Long userId) {
        java.util.List<Message> messages = messageMapper.selectList(
                new QueryWrapper<Message>()
                        .eq("to_user_id", userId).or().eq("from_user_id", userId)
                        .orderByAsc("create_time"));
        return Result.success(messages);
    }

    @PostMapping("/message/send")
    public Result<Void> sendMessage(@RequestBody Message message) {
        // 补充发送人信息
        User fromUser = userMapper.selectById(message.getFromUserId());
        if (fromUser != null) {
            message.setFromUserName(fromUser.getName());
            message.setFromUserRole(fromUser.getRole());
        }
        // 补充接收人信息
        User toUser = userMapper.selectById(message.getToUserId());
        if (toUser != null) {
            message.setToUserName(toUser.getName());
            message.setToUserRole(toUser.getRole());
        }
        messageMapper.insert(message);
        return Result.success();
    }

    // ===== 个人信息 =====
    @GetMapping("/profile/{userId}")
    public Result<User> getProfile(@PathVariable Long userId) {
        User user = userMapper.selectById(userId);
        user.setPassword(null);
        return Result.success(user);
    }

    @PostMapping("/profile/update")
    public Result<Void> updateProfile(@RequestBody User user) {
        User existing = userMapper.selectById(user.getId());
        existing.setName(user.getName());
        existing.setPhone(user.getPhone());
        existing.setRegion(user.getRegion());
        userMapper.updateById(existing);
        return Result.success();
    }

    // ===== 品种列表 =====
    @GetMapping("/variety/list")
    public Result<java.util.List<Variety>> varietyList() {
        return Result.success(varietyMapper.selectList(new QueryWrapper<>()));
    }
}