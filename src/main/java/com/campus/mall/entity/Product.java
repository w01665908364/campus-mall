/**
 * 商品实体类
 * 
 * @author 王浩
 * @description 校园文创商品信息，包括产品名称、价格、库存等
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
 * 商品实体类
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@TableName("tb_product")
public class Product implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 商品ID */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /** 商品名称 */
    private String name;

    /** 商品编码 */
    private String productNo;

    /** 分类ID */
    private Long categoryId;

    /** 商品图片（JSON数组） */
    private String images;

    /** 商品封面图 */
    private String coverImage;

    /** 商品详情（富文本） */
    private String detail;

    /** 商品描述 */
    private String description;

    /** 规格属性（JSON） */
    private String specs;

    /** 商品原价 */
    private BigDecimal originalPrice;

    /** 商品售价 */
    private BigDecimal price;

    /** 库存数量 */
    private Integer stock;

    /** 已售数量 */
    private Integer sales;

    /** 计量单位 */
    private String unit;

    /** 商品标签（JSON数组，如：新品、热销等） */
    private String tags;

    /** 排序 */
    private Integer sort;

    /** 商品状态：0-下架，1-上架 */
    private Integer status;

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
