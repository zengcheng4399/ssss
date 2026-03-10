package com.example.entity;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class Records {
    private Integer id;
    private String content;
    private BigDecimal money;
    private Integer userId;
    private String time;
    private String type;
    private String userName;
}
