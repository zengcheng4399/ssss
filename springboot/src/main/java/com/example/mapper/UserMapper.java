package com.example.mapper;

import com.example.entity.User;

import java.util.List;

public interface UserMapper {
    int insert(User user);
    void deleteById(Integer id);
    int updateById(User user);
    User selectById(Integer id);
    List<User> selectAll(User user);
    User selectByUsername(String username);
}
