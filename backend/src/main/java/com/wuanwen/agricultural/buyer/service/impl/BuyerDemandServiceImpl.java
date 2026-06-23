package com.wuanwen.agricultural.buyer.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.wuanwen.agricultural.buyer.service.BuyerDemandService;
import com.wuanwen.agricultural.entity.Demand;
import com.wuanwen.agricultural.mapper.DemandMapper;
import org.springframework.stereotype.Service;

@Service
public class BuyerDemandServiceImpl extends ServiceImpl<DemandMapper, Demand> implements BuyerDemandService {
}