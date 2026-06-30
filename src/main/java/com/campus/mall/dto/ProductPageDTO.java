/**
 * 商品分页查询DTO
 * 
 * @author 王浩
 */
package com.campus.mall.dto;

import lombok.Data;

/**
 * 商品分页查询请求参数
 */
@Data
public class ProductPageDTO {

    /** 关键字搜索 */
    private String keyword;

    /** 分类ID */
    private Long categoryId;

    /** 商品状态：1-上架，0-下架 */
    private Integer status;

    /** 排序字段：price-价格，sales-销量，createTime-创建时间 */
    private String sortBy;

    /** 排序方式：asc-升序，desc-降序 */
    private String sortOrder;

    /** 当前页码 */
    private Long current = 1L;

    /** 每页记录数 */
    private Long size = 10L;
}
