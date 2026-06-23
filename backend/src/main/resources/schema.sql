-- 农产品供需匹配平台数据库脚本
CREATE DATABASE IF NOT EXISTS agricultural DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;
USE agricultural;

-- 用户表
DROP TABLE IF EXISTS `user`;
CREATE TABLE `user` (
    `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键',
    `account` VARCHAR(50) NOT NULL COMMENT '账号',
    `password` VARCHAR(100) NOT NULL COMMENT '密码',
    `name` VARCHAR(50) DEFAULT NULL COMMENT '姓名',
    `phone` VARCHAR(20) DEFAULT NULL COMMENT '联系电话',
    `region` VARCHAR(100) DEFAULT NULL COMMENT '所在地区',
    `role` VARCHAR(20) NOT NULL COMMENT '角色：admin/farmer/buyer',
    `status` INT NOT NULL DEFAULT 1 COMMENT '状态：1正常 0禁用',
    `create_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '注册时间',
    `deleted` INT NOT NULL DEFAULT 0 COMMENT '逻辑删除：0未删除 1已删除',
    PRIMARY KEY (`id`),
    UNIQUE KEY `uk_account_role` (`account`, `role`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户表';

-- 农产品品种表
DROP TABLE IF EXISTS `variety`;
CREATE TABLE `variety` (
    `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键',
    `name` VARCHAR(50) NOT NULL COMMENT '品种名称',
    `deleted` INT NOT NULL DEFAULT 0 COMMENT '逻辑删除',
    PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='农产品品种表';

-- 供应表（农户发布）
DROP TABLE IF EXISTS `supply`;
CREATE TABLE `supply` (
    `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键',
    `user_id` BIGINT NOT NULL COMMENT '发布农户ID',
    `variety_id` BIGINT NOT NULL COMMENT '品种ID',
    `variety_name` VARCHAR(50) NOT NULL COMMENT '品种名称',
    `quantity` DECIMAL(10,2) NOT NULL COMMENT '供应数量（吨）',
    `unit_price` DECIMAL(10,2) NOT NULL COMMENT '单价（元/斤）',
    `origin` VARCHAR(100) DEFAULT NULL COMMENT '产地',
    `listing_date` DATE DEFAULT NULL COMMENT '上市时间',
    `description` VARCHAR(500) DEFAULT NULL COMMENT '产品描述',
    `status` VARCHAR(20) NOT NULL DEFAULT 'pending' COMMENT '状态：pending待审核/listed已上架/unlisted已下架/rejected已驳回',
    `create_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    `deleted` INT NOT NULL DEFAULT 0 COMMENT '逻辑删除',
    PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='供应表';

-- 需求表（采购商发布）
DROP TABLE IF EXISTS `demand`;
CREATE TABLE `demand` (
    `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键',
    `user_id` BIGINT NOT NULL COMMENT '发布采购商ID',
    `variety_id` BIGINT NOT NULL COMMENT '品种ID',
    `variety_name` VARCHAR(50) NOT NULL COMMENT '品种名称',
    `quantity` DECIMAL(10,2) NOT NULL COMMENT '需求数量（吨）',
    `expected_price` DECIMAL(10,2) NOT NULL COMMENT '期望价格（元/斤）',
    `delivery_address` VARCHAR(200) DEFAULT NULL COMMENT '收货地址',
    `delivery_time` DATE DEFAULT NULL COMMENT '收货时间',
    `remarks` VARCHAR(500) DEFAULT NULL COMMENT '备注',
    `status` VARCHAR(20) NOT NULL DEFAULT 'pending' COMMENT '状态：pending待审核/active进行中/closed已关闭/rejected已驳回',
    `create_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    `deleted` INT NOT NULL DEFAULT 0 COMMENT '逻辑删除',
    PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='需求表';

-- 留言表
DROP TABLE IF EXISTS `message`;
CREATE TABLE `message` (
    `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键',
    `from_user_id` BIGINT NOT NULL COMMENT '发送人ID',
    `from_user_name` VARCHAR(50) DEFAULT NULL COMMENT '发送人姓名',
    `from_user_role` VARCHAR(20) DEFAULT NULL COMMENT '发送人角色',
    `to_user_id` BIGINT NOT NULL COMMENT '接收人ID',
    `to_user_name` VARCHAR(50) DEFAULT NULL COMMENT '接收人姓名',
    `to_user_role` VARCHAR(20) DEFAULT NULL COMMENT '接收人角色',
    `related_id` BIGINT DEFAULT NULL COMMENT '关联的供应或需求ID',
    `related_type` VARCHAR(20) DEFAULT NULL COMMENT '关联类型：supply/demand',
    `content` VARCHAR(500) NOT NULL COMMENT '留言内容',
    `create_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '发送时间',
    `deleted` INT NOT NULL DEFAULT 0 COMMENT '逻辑删除',
    PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='留言表';

-- 系统设置表
DROP TABLE IF EXISTS `system_setting`;
CREATE TABLE `system_setting` (
    `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键',
    `platform_name` VARCHAR(100) NOT NULL DEFAULT '农产品供需匹配平台' COMMENT '平台名称',
    `admin_password` VARCHAR(100) NOT NULL DEFAULT 'admin123' COMMENT '管理员密码',
    `deleted` INT NOT NULL DEFAULT 0 COMMENT '逻辑删除',
    PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='系统设置表';

-- 初始化数据
-- 品种数据
INSERT INTO `variety` (`name`) VALUES ('苹果'), ('小麦'), ('玉米'), ('大豆'), ('梨'), ('水稻'), ('花生'), ('红薯');

-- 系统设置
INSERT INTO `system_setting` (`platform_name`, `admin_password`) VALUES ('农产品供需匹配平台', 'admin123');

-- 管理员账号
INSERT INTO `user` (`account`, `password`, `name`, `role`, `status`) VALUES ('admin', 'admin123', '管理员', 'admin', 1);

-- 示例农户
INSERT INTO `user` (`account`, `password`, `name`, `phone`, `region`, `role`, `status`) VALUES ('farmer001', '123456', '张三', '13800138000', '山东烟台', 'farmer', 1);

-- 示例采购商
INSERT INTO `user` (`account`, `password`, `name`, `phone`, `region`, `role`, `status`) VALUES ('buyer001', '123456', '李四', '13900139000', '江苏南京', 'buyer', 1);

-- 示例供应数据
INSERT INTO `supply` (`user_id`, `variety_id`, `variety_name`, `quantity`, `unit_price`, `origin`, `listing_date`, `description`, `status`) VALUES (2, 1, '苹果', 50, 3.2, '山东烟台', '2024-10-01', '优质红富士苹果，甜脆可口', 'listed');
INSERT INTO `supply` (`user_id`, `variety_id`, `variety_name`, `quantity`, `unit_price`, `origin`, `listing_date`, `description`, `status`) VALUES (2, 5, '梨', 30, 2.5, '山东烟台', '2024-09-15', '新鲜梨子，水分充足', 'pending');

-- 示例需求数据
INSERT INTO `demand` (`user_id`, `variety_id`, `variety_name`, `quantity`, `expected_price`, `delivery_address`, `delivery_time`, `remarks`, `status`) VALUES (3, 2, '小麦', 100, 2.8, '河南郑州', '2024-06-01', '需冬小麦，品质优良', 'active');