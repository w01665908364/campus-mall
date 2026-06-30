/**
 * 商品详情响应VO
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
 * 商品详情响应数据
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProductDetailVO {

    /** 商品ID */
    private Long id;

    /** 商品名称 */
    private String name;

    /** 商品编码 */
    private String productNo;

    /** 分类ID */
    private Long categoryId;

    /** 分类名称 */
    private String categoryName;

    /** 商品图片列表 */
    private List<String> images;

    /** 封面图 */
    private String coverImage;

    /** 商品详情 */
    private String detail;

    /** 商品描述 */
    private String description;

    /** 规格属性 */
    private List<SpecVO> specs;

    /** 原价 */
    private BigDecimal originalPrice;

    /** 现价 */
    private BigDecimal price;

    /** 库存 */
    private Integer stock;

    /** 已售数量 */
    private Integer sales;

    /** 单位 */
    private String unit;

    /** 标签 */
    private List<String> tags;

    /** 商品状态 */
    private Integer status;

    /** 创建时间 */
    private LocalDateTime createTime;

    /**
     * 规格VO
     */
    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class SpecVO {
        private String name;
        private String value;
    }
}
