/**
 * 订单服务接口
 * 
 * @author 王浩
 */
package com.campus.mall.service;

import com.campus.mall.dto.CreateOrderDTO;
import com.campus.mall.entity.Order;
import com.campus.mall.vo.OrderDetailVO;

import java.util.List;

/**
 * 订单服务接口
 */
public interface OrderService {

    /**
     * 创建订单
     * 
     * @param userId 用户ID
     * @param dto    订单信息
     * @return 订单信息
     */
    Order createOrder(Long userId, CreateOrderDTO dto);

    /**
     * 获取订单详情
     * 
     * @param userId  用户ID
     * @param orderId 订单ID
     * @return 订单详情
     */
    OrderDetailVO getOrderDetail(Long userId, Long orderId);

    /**
     * 获取用户订单列表
     * 
     * @param userId 用户ID
     * @param status 订单状态（可选）
     * @param page   页码
     * @param size   每页数量
     * @return 订单列表
     */
    List<Order> getUserOrders(Long userId, Integer status, Integer page, Integer size);

    /**
     * 取消订单
     * 
     * @param userId  用户ID
     * @param orderId 订单ID
     */
    void cancelOrder(Long userId, Long orderId);

    /**
     * 确认收货
     * 
     * @param userId  用户ID
     * @param orderId 订单ID
     */
    void confirmReceive(Long userId, Long orderId);

    /**
     * 支付订单
     * 
     * @param userId  用户ID
     * @param orderNo 订单编号
     */
    void payOrder(Long userId, String orderNo);
}
