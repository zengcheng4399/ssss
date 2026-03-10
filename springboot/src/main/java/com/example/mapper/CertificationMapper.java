package com.example.mapper;

import com.example.entity.Certification;

import java.util.List;

public interface CertificationMapper {
    int insert(Certification certification);
    int deleteById(Integer id);
    int updateById(Certification certification);
    Certification selectById(Integer id);
    List<Certification> selectAll(Certification certification);
    /**
     *
     * 从certification表中查询用户
     */
    Certification selectByUserId(Integer userId);
}
