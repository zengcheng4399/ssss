package com.example.entity;

import lombok.Data;
import java.math.BigDecimal;
/*
用户实体类
 */
@Data
public class User extends Account {

    /** ID */
    private Integer id;
    /** 用户名 */
    private String username;
    /** 密码 */
    private String password;
    /** 姓名 */
    private String name;
    /** 电话 */
    private String phone;
    /** 头像 */
    private String avatar;
    /** 角色标识 */
    private String role;
    /** 性别 */
    private String sex;
    /** 账户余额 */
    private BigDecimal account;

}