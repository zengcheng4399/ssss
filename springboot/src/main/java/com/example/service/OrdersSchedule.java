package com.example.service;

import cn.hutool.core.date.DateTime;
import cn.hutool.core.date.DateUnit;
import cn.hutool.core.date.DateUtil;
import cn.hutool.db.sql.Order;
import com.example.common.enums.OrderStatusEnum;
import com.example.entity.Orders;
import com.example.entity.User;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import javax.annotation.Resource;
import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

/**
 * 定时任务类：扫描订单时间状态，取消超时订单
 */
@Component
public class OrdersSchedule {
    private static Logger log = LoggerFactory.getLogger(OrdersSchedule.class);

    @Resource
    OrdersService ordersService;

    @Resource
    UserService userService;

    @Scheduled(fixedRate = 100000) //上一次任务开始执行时，到下一次任务执行的时间，单位：毫秒
    public void task() {
        log.info("========================订单扫描任务开始========================");
        Orders params= new Orders();
        params.setStatus(OrderStatusEnum.NO_ACCEPT.getValue());
        List<Orders> ordersList=ordersService.selectAll(params);
        for (Orders orders:ordersList) {
            String time=orders.getTime();
            DateTime dateTime=DateUtil.parseDateTime(time);
            long seconds=DateUtil.between(dateTime,new Date(),DateUnit.SECOND);
            if(seconds>=1800){
                orders.setStatus(OrderStatusEnum.CANCEL.getValue());
                ordersService.updateById(orders);

                User user=userService.selectById(orders.getUserId());
                user.setAccount(user.getAccount().add(BigDecimal.valueOf(orders.getPrice())));
                userService.updateById(user);
            }
        }

        log.info("========================订单扫描任务结束========================");
    }
}
