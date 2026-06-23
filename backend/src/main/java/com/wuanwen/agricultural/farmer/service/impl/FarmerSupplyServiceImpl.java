package com.wuanwen.agricultural.farmer.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.wuanwen.agricultural.farmer.service.FarmerSupplyService;
import com.wuanwen.agricultural.entity.Supply;
import com.wuanwen.agricultural.mapper.SupplyMapper;
import org.springframework.stereotype.Service;

@Service
public class FarmerSupplyServiceImpl extends ServiceImpl<SupplyMapper, Supply> implements FarmerSupplyService {
}