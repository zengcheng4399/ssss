package com.example.entity;

import lombok.Data;

@Data
public class Orders {
    private Integer id;
    private String orderNo;
    private String name;
    private String descr;
    private String img;
    private String type;
    private Double weight;
    private Double price;
    private Integer userId;
    private Integer acceptId;
    private String time;
    private String acceptTime;
    private String status;
    private Integer addressId;
    private Integer targetId;
    private String comment;
    private String userName;
    private String acceptName;
    private Integer range;
    private Address address;
    private Address targetAddress;
}
