/**
 * 订单控制器
 * 
 * @author 王浩
 * @description 用户端订单相关接口
 */
package com.campus.mall.controller.user;

import com.campus.mall.common.PageResult;
import com.campus.mall.common.Result;
import com.campus.mall.dto.CreateOrderDTO;
import com.campus.mall.entity.Order;
import com.campus.mall.service.OrderService;
import com.campus.mall.vo.OrderDetailVO;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 用户端 - 订单控制器
 */
@RestController
@RequestMapping("/api/order")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    /**
     * 创建订单
     */
    @PostMapping("/create")
    public Result<Order> createOrder(@RequestBody @Validated CreateOrderDTO dto) {
        // TODO: 从Token中获取用户ID
        Long userId = 1L;
        return Result.success(orderService.createOrder(userId, dto));
    }


    /* 获取订单列表
     */
    @GetMapping("/list")
    public Result<PageResult<Order>> getOrderList(
            @RequestParam(required = false) Integer status,
            @RequestParam(defaultValue = "1") Integer page,
            @RequestParam(defaultValue = "10") Integer size) {
        // TODO: 从Token中获取用户ID
        Long userId = 1L;
        List<Order> orders = orderService.getUserOrders(userId, status, page, size);
        return Result.success(PageResult.success((long) orders.size(), orders));
    }

    /**
     * 获取订单详情
     */
    @GetMapping("/{orderId}")
    public Result<OrderDetailVO> getOrderDetail(@PathVariable Long orderId) {
        // TODO: 从Token中获取用户ID
        Long userId = 1L;
        return Result.success(orderService.getOrderDetail(userId, orderId));
    }

    /**
     * 取消订单
     */
    @PutMapping("/{orderId}/cancel")
    public Result<Void> cancelOrder(@PathVariable Long orderId) {
        // TODO: 从Token中获取用户ID
        Long userId = 1L;
        orderService.cancelOrder(userId, orderId);
        return Result.success();
    }

    /**
     * 确认收货
     */
    @PutMapping("/{orderId}/receive")
    public Result<Void> confirmReceive(@PathVariable Long orderId) {
        // TODO: 从Token中获取用户ID
        Long userId = 1L;
        orderService.confirmReceive(userId, orderId);
        return Result.success();
    }

    /**
     * 支付订单
     */
    @PostMapping("/pay")
    public Result<Void> payOrder(@RequestParam String orderNo) {
        // TODO: 从Token中获取用户ID
        Long userId = 1L;
        orderService.payOrder(userId, orderNo);
        return Result.success();
    }
}
