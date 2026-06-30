/**
 * 商品服务接口
 * 
 * @author 王浩
 */
package com.campus.mall.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.campus.mall.dto.ProductPageDTO;
import com.campus.mall.entity.Product;
import com.campus.mall.vo.ProductDetailVO;

import java.util.List;

/**
 * 商品服务接口
 */
public interface ProductService {

    /**
     * 分页查询商品列表
     * 
     * @param dto 查询参数
     * @return 分页结果
     */
    IPage<Product> getProductPage(ProductPageDTO dto);

    /**
     * 获取商品详情
     * 
     * @param productId 商品ID
     * @return 商品详情
     */
    ProductDetailVO getProductDetail(Long productId);

    /**
     * 获取热门商品
     * 
     * @param limit 数量
     * @return 商品列表
     */
    List<Product> getHotProducts(Integer limit);

    /**
     * 获取新品商品
     * 
     * @param limit 数量
     * @return 商品列表
     */
    List<Product> getNewProducts(Integer limit);

    /**
     * 添加商品
     * 
     * @param product 商品信息
     */
    void addProduct(Product product);

    /**
     * 更新商品
     * 
     * @param product 商品信息
     */
    void updateProduct(Product product);

    /**
     * 删除商品
     * 
     * @param productId 商品ID
     */
    void deleteProduct(Long productId);

    /**
     * 更新商品状态
     * 
     * @param productId 商品ID
     * @param status    状态
     */
    void updateProductStatus(Long productId, Integer status);
}
