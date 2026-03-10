package com.example.mapper;

import com.example.entity.Records;

import java.util.List;

public interface RecordsMapper {
    int insert(Records record);
    int deleteById(Integer id);
    int updateById(Records record);
    Records selectById(Integer id);
    List<Records> selectAll(Records records);
}
