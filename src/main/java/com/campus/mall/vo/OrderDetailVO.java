/**
 * 订单详情响应VO
 * 
 * @author 王浩
 */
package com.campus.mall.vo;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/**
 * 订单详情响应数据
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OrderDetailVO {

    /** 订单ID */
    private Long id;

    /** 订单编号 */
    private String orderNo;

    /** 订单状态 */
    private Integer status;

    /** 订单状态名称 */
    private String statusName;

    /** 订单总金额 */
    private BigDecimal totalAmount;

    /** 运费金额 */
    private BigDecimal freightAmount;

    /** 优惠金额 */
    private BigDecimal discountAmount;

    /** 实付金额 */
    private BigDecimal payAmount;

    /** 收货人 */
    private String receiverName;

    /** 联系电话 */
    private String receiverPhone;

    /** 收货地址 */
    private String receiverAddress;

    /** 订单备注 */
    private String remark;

    /** 支付方式 */
    private Integer payType;

    /** 支付时间 */
    private LocalDateTime payTime;

    /** 发货时间 */
    private LocalDateTime shipTime;

    /** 收货时间 */
    private LocalDateTime receiveTime;

    /** 下单时间 */
    private LocalDateTime createTime;

    /** 订单项列表 */
    private List<OrderItemVO> items;

    /**
     * 订单项VO
     */
    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class OrderItemVO {
        /** 订单项ID */
        private Long id;
        
        /** 商品ID */
        private Long productId;
        
        /** 商品名称 */
        private String productName;
        
        /** 商品图片 */
        private String coverImage;
        
        /** 规格 */
        private String specs;
        
        /** 单价 */
        private BigDecimal price;
        
        /** 数量 */
        private Integer quantity;
        
        /** 小计 */
        private BigDecimal subtotal;
    }
}
