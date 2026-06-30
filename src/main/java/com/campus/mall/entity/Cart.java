/**
 * 购物车实体类
 * 
 * @author 王浩
 * @description 用户购物车商品信息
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
 * 购物车实体类
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@TableName("tb_cart")
public class Cart implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 购物车ID */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /** 用户ID */
    private Long userId;

    /** 商品ID */
    private Long productId;

    /** 商品规格ID（可选） */
    private Long skuId;

    /** 商品数量 */
    private Integer quantity;

    /** 添加时间 */
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    /** 更新时间 */
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;

    // ==================== 非数据库字段 ====================

    /** 商品名称（非数据库字段） */
    @TableField(exist = false)
    private String productName;

    /** 商品图片（非数据库字段） */
    @TableField(exist = false)
    private String coverImage;

    /** 商品价格（非数据库字段） */
    @TableField(exist = false)
    private BigDecimal price;

    /** 小计金额（非数据库字段） */
    @TableField(exist = false)
    private BigDecimal subtotal;
}
