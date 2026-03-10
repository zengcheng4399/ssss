package com.example.service;

import cn.hutool.core.util.ObjectUtil;
import com.example.entity.Address;
import com.example.mapper.AddressMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;

import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

@Service
public class AddressService {

    @Resource
    private AddressMapper addressMapper;

    public void  add(Address address){
        if(ObjectUtil.isNotNull(address.getId())){
            this.updateById(address);

        }else {
            addressMapper.insert(address);
        }

    }




    public void deleteById(Integer id) {
        addressMapper.deleteById(id);
    }

public void updateById(Address address) {
        addressMapper.updateById(address);
    }

    public  void deleteBatch(List<Integer> ids){
        for(Integer id : ids){
            addressMapper.deleteById(id);
        }
    }

    public Address selectById(Integer id){
       
        return  addressMapper.selectById(id);
    }

    public List<Address> selectAll(Address address){
        return addressMapper.selectAll(address);
    }

    public PageInfo<Address> selectPage(Address address, Integer pageNum, Integer pageSize){
        PageHelper.startPage(pageNum, pageSize);
        List<Address> list = addressMapper.selectAll(address);
        return PageInfo.of(list);


    }

}
