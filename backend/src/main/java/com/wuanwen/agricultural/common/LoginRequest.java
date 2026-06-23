package com.wuanwen.agricultural.common;

import lombok.Data;

@Data
public class LoginRequest {
    private String account;
    private String password;
    private String role; // admin/farmer/buyer
}