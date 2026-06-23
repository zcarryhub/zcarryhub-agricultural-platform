package com.wuanwen.agricultural.buyer.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.wuanwen.agricultural.common.Result;
import com.wuanwen.agricultural.entity.*;
import com.wuanwen.agricultural.buyer.service.BuyerDemandService;
import com.wuanwen.agricultural.mapper.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/buyer")
public class BuyerController {

    @Autowired
    private BuyerDemandService demandService;
    @Autowired
    private DemandMapper demandMapper;
    @Autowired
    private SupplyMapper supplyMapper;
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
        data.put("myDemand", demandMapper.selectCount(new QueryWrapper<Demand>().eq("user_id", userId)));
        data.put("matched", demandMapper.selectCount(new QueryWrapper<Demand>().eq("user_id", userId).eq("status", "active")));
        // 意向货源 = 已上架的匹配供应数
        java.util.List<Long> myVarietyIds = new java.util.ArrayList<>();
        demandMapper.selectList(new QueryWrapper<Demand>().eq("user_id", userId).eq("status", "active"))
                .forEach(d -> myVarietyIds.add(d.getVarietyId()));
        if (myVarietyIds.isEmpty()) {
            data.put("intendedSource", 0);
        } else {
            data.put("intendedSource", supplyMapper.selectCount(
                    new QueryWrapper<Supply>().eq("status", "listed").in("variety_id", myVarietyIds)));
        }
        return Result.success(data);
    }

    // ===== 发布需求 =====
    @PostMapping("/demand/publish")
    public Result<Void> publishDemand(@RequestBody Demand demand) {
        demand.setStatus("pending");
        Variety variety = varietyMapper.selectById(demand.getVarietyId());
        if (variety != null) {
            demand.setVarietyName(variety.getName());
        }
        demandMapper.insert(demand);
        return Result.success();
    }

    // ===== 我的需求 =====
    @GetMapping("/demand/list/{userId}")
    public Result<Page<Demand>> myDemand(@PathVariable Long userId,
                                          @RequestParam(defaultValue = "1") Integer page,
                                          @RequestParam(defaultValue = "10") Integer size) {
        Page<Demand> demandPage = new Page<>(page, size);
        demandMapper.selectPage(demandPage, new QueryWrapper<Demand>().eq("user_id", userId).orderByDesc("create_time"));
        return Result.success(demandPage);
    }

    @PostMapping("/demand/edit")
    public Result<Void> editDemand(@RequestBody Demand demand) {
        demandMapper.updateById(demand);
        return Result.success();
    }

    @PostMapping("/demand/close/{id}")
    public Result<Void> closeDemand(@PathVariable Long id) {
        Demand demand = demandMapper.selectById(id);
        demand.setStatus("closed");
        demandMapper.updateById(demand);
        return Result.success();
    }

    // ===== 推荐供应 =====
    @GetMapping("/recommend/supply/{userId}")
    public Result<Page<Supply>> recommendSupply(@PathVariable Long userId,
                                                  @RequestParam(defaultValue = "1") Integer page,
                                                  @RequestParam(defaultValue = "10") Integer size) {
        java.util.List<Long> myVarietyIds = new java.util.ArrayList<>();
        demandMapper.selectList(new QueryWrapper<Demand>().eq("user_id", userId).eq("status", "active"))
                .forEach(d -> myVarietyIds.add(d.getVarietyId()));
        Page<Supply> supplyPage = new Page<>(page, size);
        if (myVarietyIds.isEmpty()) {
            supplyPage.setRecords(new java.util.ArrayList<>());
            supplyPage.setTotal(0);
        } else {
            supplyMapper.selectPage(supplyPage, new QueryWrapper<Supply>()
                    .eq("status", "listed")
                    .in("variety_id", myVarietyIds)
                    .orderByDesc("create_time"));
        }
        return Result.success(supplyPage);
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
        User fromUser = userMapper.selectById(message.getFromUserId());
        if (fromUser != null) {
            message.setFromUserName(fromUser.getName());
            message.setFromUserRole(fromUser.getRole());
        }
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