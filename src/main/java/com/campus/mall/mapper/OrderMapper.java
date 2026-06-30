/**
 * 订单 Mapper 接口
 * 
 * @author 王浩
 */
package com.campus.mall.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.campus.mall.entity.Order;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

/**
 * 订单Mapper接口
 */
@Mapper
public interface OrderMapper extends BaseMapper<Order> {

    /**
     * 根据订单编号查询订单
     * 
     * @param orderNo 订单编号
     * @return 订单信息
     */
    Order selectByOrderNo(@Param("orderNo") String orderNo);
}
