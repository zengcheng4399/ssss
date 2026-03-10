package com.example.service;

import cn.hutool.core.date.DateUnit;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.IdUtil;
import com.example.common.enums.OrderStatusEnum;
import com.example.common.enums.ResultCodeEnum;
import com.example.entity.Account;
import com.example.entity.Address;
import com.example.entity.Orders;
import com.example.entity.User;
import com.example.exception.CustomException;
import com.example.mapper.OrdersMapper;
import com.example.utils.TokenUtils;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

@Service
public class OrdersService {
    @Resource
    private OrdersMapper ordersMapper;
    @Resource
    private UserService userService;
    @Resource
    AddressService addressService;

    public void add(Orders orders){
        ordersMapper.insert(orders);
    }
    public void updateById(Integer id){
        ordersMapper.deleteById(id);
    }
    public void deleteBatch(List<Integer> ids){
        for (Integer id : ids){
            ordersMapper.deleteById(id);
        }
    }
    public void updateById(Orders orders){
        ordersMapper.updateById(orders);
    }
    public Orders selectById(Integer id){
        Orders orders = ordersMapper.selectById(id);
        Address address = addressService.selectById(orders.getAddressId());
        orders.setAddress(address);
        Address targetAddress = addressService.selectById(orders.getAddressId());
        orders.setTargetAddress(targetAddress);
        return orders;
    }
    public List<Orders> selectAll(Orders orders){
        List<Orders> ordersList = ordersMapper.selectAll(orders);
        for (Orders o : ordersList) {
            String time = o.getTime();
            Date date = new Date();
            int range=(int) DateUtil.between(DateUtil.parseDateTime(time),date, DateUnit.MINUTE);
            o.setRange(range);
        }
        return ordersList;
    }
    public PageInfo<Orders> selectPage(Orders orders, Integer pageNum, Integer pageSize){
        PageHelper.startPage(pageNum, pageSize);
        List<Orders> list = ordersMapper.selectAll(orders);
        return PageInfo.of(list);
    }
    public void addOrders(Orders orders){
        Account currentUser= TokenUtils.getCurrentUser();
        BigDecimal account=currentUser.getAccount();
        Double price=orders.getPrice();
        if (price >account.doubleValue()){
            throw new CustomException(ResultCodeEnum.ACCOUNT_LIMIT_ERROR);

        }
        currentUser.setAccount(account.subtract(BigDecimal.valueOf(price)));
        userService.updateById((User)currentUser);

        orders.setUserId(currentUser.getId());
        orders.setOrderNo(IdUtil.getSnowflakeNextIdStr());
        orders.setStatus(OrderStatusEnum.NO_ACCEPT.getValue());
        orders.setTime(DateUtil.now());
        ordersMapper.insert(orders);
    }
}
