/**
 * 购物车服务接口
 * 
 * @author 王浩
 */
package com.campus.mall.service;

import com.campus.mall.entity.Cart;

import java.util.List;

/**
 * 购物车服务接口
 */
public interface CartService {

    /**
     * 获取用户购物车列表
     * 
     * @param userId 用户ID
     * @return 购物车列表
     */
    List<Cart> getCartList(Long userId);

    /**
     * 添加商品到购物车
     * 
     * @param userId    用户ID
     * @param productId 商品ID
     * @param quantity  数量
     */
    void addToCart(Long userId, Long productId, Integer quantity);

    /**
     * 更新购物车商品数量
     * 
     * @param userId   用户ID
     * @param cartId   购物车ID
     * @param quantity 数量
     */
    void updateCartQuantity(Long userId, Long cartId, Integer quantity);

    /**
     * 删除购物车商品
     * 
     * @param userId 用户ID
     * @param cartId 购物车ID
     */
    void deleteCartItem(Long userId, Long cartId);

    /**
     * 清空购物车
     * 
     * @param userId 用户ID
     */
    void clearCart(Long userId);
}
