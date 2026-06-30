/**
 * 订单项实体类
 * 
 * @author 王浩
 * @description 订单商品明细信息
 */
package com.campus.mall.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 订单项实体类
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@TableName("tb_order_item")
public class OrderItem implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 订单项ID */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /** 订单ID */
    private Long orderId;

    /** 订单编号 */
    private String orderNo;

    /** 商品ID */
    private Long productId;

    /** 商品规格ID（可选） */
    private Long skuId;

    /** 商品名称 */
    private String productName;

    /** 商品图片 */
    private String coverImage;

    /** 商品规格（JSON） */
    private String specs;

    /** 商品单价 */
    private BigDecimal price;

    /** 商品数量 */
    private Integer quantity;

    /** 小计金额 */
    private BigDecimal subtotal;

    /** 删除标记：0-未删除，1-已删除 */
    @TableLogic
    private Integer deleted;

    /** 创建时间 */
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    /** 更新时间 */
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;
}
