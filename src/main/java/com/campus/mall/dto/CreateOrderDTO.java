/**
 * 创建订单请求DTO
 * 
 * @author 王浩
 */
package com.campus.mall.dto;

import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.util.List;

/**
 * 创建订单请求参数
 */
@Data
public class CreateOrderDTO {

    /** 地址ID */
    @NotNull(message = "收货地址不能为空")
    private Long addressId;

    /** 备注 */
    private String remark;

    /** 购物车ID列表（从购物车结算时使用） */
    private List<Long> cartIds;

    /** 商品信息列表（直接购买时使用） */
    private List<OrderItemDTO> items;

    /** 支付方式 */
    @NotBlank(message = "支付方式不能为空")
    private String payType;

    /**
     * 订单商品项DTO
     */
    @Data
    public static class OrderItemDTO {
        /** 商品ID */
        @NotNull(message = "商品ID不能为空")
        private Long productId;
        
        /** 购买数量 */
        @NotNull(message = "购买数量不能为空")
        private Integer quantity;
    }
}
