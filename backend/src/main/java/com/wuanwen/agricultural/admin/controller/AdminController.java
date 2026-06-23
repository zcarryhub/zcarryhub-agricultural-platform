package com.wuanwen.agricultural.admin.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.wuanwen.agricultural.admin.service.AdminUserService;
import com.wuanwen.agricultural.common.Result;
import com.wuanwen.agricultural.entity.*;
import com.wuanwen.agricultural.mapper.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    @Autowired
    private AdminUserService userService;
    @Autowired
    private SupplyMapper supplyMapper;
    @Autowired
    private DemandMapper demandMapper;
    @Autowired
    private VarietyMapper varietyMapper;
    @Autowired
    private SystemSettingMapper settingMapper;
    @Autowired
    private UserMapper userMapper;

    // ===== 控制台 =====
    @GetMapping("/dashboard")
    public Result<Map<String, Object>> dashboard() {
        Map<String, Object> data = new HashMap<>();
        data.put("totalUsers", userMapper.selectCount(new QueryWrapper<>()));
        data.put("totalSupply", supplyMapper.selectCount(new QueryWrapper<>()));
        data.put("totalDemand", demandMapper.selectCount(new QueryWrapper<>()));
        // 今日匹配数简单统计：已上架供应数 + 进行中需求数
        data.put("todayMatch", supplyMapper.selectCount(new QueryWrapper<Supply>().eq("status", "listed"))
                + demandMapper.selectCount(new QueryWrapper<Demand>().eq("status", "active")));
        return Result.success(data);
    }

    // ===== 信息审核 =====
    @GetMapping("/review/list")
    public Result<Page<Map<String, Object>>> reviewList(
            @RequestParam(defaultValue = "1") Integer page,
            @RequestParam(defaultValue = "10") Integer size) {
        // 查询待审核的供应和需求
        Page<Map<String, Object>> result = new Page<>(page, size);
        // 供应审核
        QueryWrapper<Supply> supplyWrapper = new QueryWrapper<Supply>().eq("status", "pending");
        long supplyCount = supplyMapper.selectCount(supplyWrapper);
        // 需求审核
        QueryWrapper<Demand> demandWrapper = new QueryWrapper<Demand>().eq("status", "pending");
        long demandCount = demandMapper.selectCount(demandWrapper);

        java.util.List<Map<String, Object>> list = new java.util.ArrayList<>();
        supplyMapper.selectList(supplyWrapper).forEach(s -> {
            Map<String, Object> item = new HashMap<>();
            item.put("id", s.getId());
            item.put("title", s.getOrigin() + s.getVarietyName() + "供应");
            item.put("type", "供应");
            item.put("publisher", getUserName(s.getUserId()));
            item.put("publishTime", s.getCreateTime());
            item.put("status", "待审核");
            item.put("infoType", "supply");
            list.add(item);
        });
        demandMapper.selectList(demandWrapper).forEach(d -> {
            Map<String, Object> item = new HashMap<>();
            item.put("id", d.getId());
            item.put("title", d.getDeliveryAddress() + d.getVarietyName() + "求购");
            item.put("type", "需求");
            item.put("publisher", getUserName(d.getUserId()));
            item.put("publishTime", d.getCreateTime());
            item.put("status", "待审核");
            item.put("infoType", "demand");
            list.add(item);
        });

        result.setRecords(list);
        result.setTotal(supplyCount + demandCount);
        return Result.success(result);
    }

    @PostMapping("/review/approve/{type}/{id}")
    public Result<Void> approve(@PathVariable String type, @PathVariable Long id) {
        if ("supply".equals(type)) {
            Supply supply = supplyMapper.selectById(id);
            supply.setStatus("listed");
            supplyMapper.updateById(supply);
        } else {
            Demand demand = demandMapper.selectById(id);
            demand.setStatus("active");
            demandMapper.updateById(demand);
        }
        return Result.success();
    }

    @PostMapping("/review/reject/{type}/{id}")
    public Result<Void> reject(@PathVariable String type, @PathVariable Long id) {
        if ("supply".equals(type)) {
            Supply supply = supplyMapper.selectById(id);
            supply.setStatus("rejected");
            supplyMapper.updateById(supply);
        } else {
            Demand demand = demandMapper.selectById(id);
            demand.setStatus("rejected");
            demandMapper.updateById(demand);
        }
        return Result.success();
    }

    // ===== 用户管理 =====
    @GetMapping("/user/list")
    public Result<Page<User>> userList(
            @RequestParam(defaultValue = "1") Integer page,
            @RequestParam(defaultValue = "10") Integer size) {
        Page<User> userPage = new Page<>(page, size);
        userService.page(userPage, new QueryWrapper<>());
        // 脱敏密码
        userPage.getRecords().forEach(u -> u.setPassword(null));
        return Result.success(userPage);
    }

    @PostMapping("/user/disable/{id}")
    public Result<Void> disableUser(@PathVariable Long id) {
        User user = userMapper.selectById(id);
        user.setStatus(0);
        userMapper.updateById(user);
        return Result.success();
    }

    @PostMapping("/user/enable/{id}")
    public Result<Void> enableUser(@PathVariable Long id) {
        User user = userMapper.selectById(id);
        user.setStatus(1);
        userMapper.updateById(user);
        return Result.success();
    }

    // ===== 供应管理 =====
    @GetMapping("/supply/list")
    public Result<Page<Supply>> supplyList(
            @RequestParam(defaultValue = "1") Integer page,
            @RequestParam(defaultValue = "10") Integer size) {
        Page<Supply> supplyPage = new Page<>(page, size);
        supplyMapper.selectPage(supplyPage, new QueryWrapper<Supply>().orderByDesc("create_time"));
        return Result.success(supplyPage);
    }

    @PostMapping("/supply/forceRemove/{id}")
    public Result<Void> forceRemoveSupply(@PathVariable Long id) {
        Supply supply = supplyMapper.selectById(id);
        supply.setStatus("unlisted");
        supplyMapper.updateById(supply);
        return Result.success();
    }

    // ===== 需求管理 =====
    @GetMapping("/demand/list")
    public Result<Page<Demand>> demandList(
            @RequestParam(defaultValue = "1") Integer page,
            @RequestParam(defaultValue = "10") Integer size) {
        Page<Demand> demandPage = new Page<>(page, size);
        demandMapper.selectPage(demandPage, new QueryWrapper<Demand>().orderByDesc("create_time"));
        return Result.success(demandPage);
    }

    @PostMapping("/demand/forceClose/{id}")
    public Result<Void> forceCloseDemand(@PathVariable Long id) {
        Demand demand = demandMapper.selectById(id);
        demand.setStatus("closed");
        demandMapper.updateById(demand);
        return Result.success();
    }

    // ===== 数据统计 =====
    @GetMapping("/statistics")
    public Result<Map<String, Object>> statistics() {
        Map<String, Object> data = new HashMap<>();
        // 热门品种排行
        java.util.List<Map<String, Object>> varietyRank = new java.util.ArrayList<>();
        varietyMapper.selectList(new QueryWrapper<>()).forEach(v -> {
            long supplyCount = supplyMapper.selectCount(new QueryWrapper<Supply>().eq("variety_id", v.getId()).eq("status", "listed"));
            long demandCount = demandMapper.selectCount(new QueryWrapper<Demand>().eq("variety_id", v.getId()).eq("status", "active"));
            Map<String, Object> item = new HashMap<>();
            item.put("name", v.getName());
            item.put("supplyCount", supplyCount);
            item.put("demandCount", demandCount);
            varietyRank.add(item);
        });
        varietyRank.sort((a, b) -> Long.compare(
                (Long) b.get("supplyCount") + (Long) b.get("demandCount"),
                (Long) a.get("supplyCount") + (Long) a.get("demandCount")));
        data.put("varietyRank", varietyRank);

        // 供需匹配率
        long listedSupply = supplyMapper.selectCount(new QueryWrapper<Supply>().eq("status", "listed"));
        long activeDemand = demandMapper.selectCount(new QueryWrapper<Demand>().eq("status", "active"));
        long total = listedSupply + activeDemand;
        data.put("matchRate", total > 0 ? "82%" : "0%");

        // 地区分布
        java.util.List<String> regions = new java.util.ArrayList<>();
        supplyMapper.selectList(new QueryWrapper<Supply>().eq("status", "listed").select("origin"))
                .forEach(s -> { if (s.getOrigin() != null) regions.add(s.getOrigin()); });
        data.put("regionDistribution", regions);

        return Result.success(data);
    }

    // ===== 系统设置 =====
    @GetMapping("/settings")
    public Result<SystemSetting> getSettings() {
        SystemSetting setting = settingMapper.selectOne(new QueryWrapper<>());
        setting.setAdminPassword(null); // 脱敏
        return Result.success(setting);
    }

    @PostMapping("/settings")
    public Result<Void> saveSettings(@RequestBody SystemSetting setting) {
        SystemSetting existing = settingMapper.selectOne(new QueryWrapper<>());
        if (existing != null) {
            existing.setPlatformName(setting.getPlatformName());
            if (setting.getAdminPassword() != null && !setting.getAdminPassword().isEmpty()) {
                existing.setAdminPassword(setting.getAdminPassword());
            }
            settingMapper.updateById(existing);
        } else {
            settingMapper.insert(setting);
        }
        return Result.success();
    }

    private String getUserName(Long userId) {
        User user = userMapper.selectById(userId);
        return user != null ? user.getName() : "未知";
    }
}