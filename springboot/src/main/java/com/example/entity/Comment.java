package com.example.entity;

import lombok.Data;

@Data
public class Comment {
    private Integer id;
    private String content;
    private Double star;
    private Integer userId;
    private Integer acceptId;
    private Integer orderId;
    private String time;
}
