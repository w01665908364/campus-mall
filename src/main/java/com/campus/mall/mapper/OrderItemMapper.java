/**
 * 订单项 Mapper 接口
 * 
 * @author 王浩
 */
package com.campus.mall.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.campus.mall.entity.OrderItem;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 订单项Mapper接口
 */
@Mapper
public interface OrderItemMapper extends BaseMapper<OrderItem> {

    /**
     * 根据订单ID查询订单项列表
     * 
     * @param orderId 订单ID
     * @return 订单项列表
     */
    List<OrderItem> selectByOrderId(@Param("orderId") Long orderId);
}
