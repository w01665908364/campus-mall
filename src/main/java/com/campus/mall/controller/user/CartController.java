/**
 * 购物车控制器
 * 
 * @author 王浩
 * @description 用户端购物车相关接口
 */
package com.campus.mall.controller.user;

import com.campus.mall.common.Result;
import com.campus.mall.entity.Cart;
import com.campus.mall.service.CartService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 用户端 - 购物车控制器
 */
@RestController
@RequestMapping("/api/cart")
@RequiredArgsConstructor
public class CartController {

    private final CartService cartService;

    /**
     * 获取购物车列表
     */
    @GetMapping("/list")
    public Result<List<Cart>> getCartList() {
        // TODO: 从Token中获取用户ID
        Long userId = 1L;
        return Result.success(cartService.getCartList(userId));
    }

    /**
     * 添加商品到购物车
     */
    @PostMapping("/add")
    public Result<Void> addToCart(
            @RequestParam Long productId,
            @RequestParam(defaultValue = "1") Integer quantity) {
        // TODO: 从Token中获取用户ID
        Long userId = 1L;
        cartService.addToCart(userId, productId, quantity);
        return Result.success();
    }

    /**
     * 更新购物车商品数量
     */
    @PutMapping("/update")
    public Result<Void> updateCartQuantity(
            @RequestParam Long cartId,
            @RequestParam Integer quantity) {
        // TODO: 从Token中获取用户ID
        Long userId = 1L;
        cartService.updateCartQuantity(userId, cartId, quantity);
        return Result.success();
    }

    /**
     * 删除购物车商品
     */
    @DeleteMapping("/{cartId}")
    public Result<Void> deleteCartItem(@PathVariable Long cartId) {
        // TODO: 从Token中获取用户ID
        Long userId = 1L;
        cartService.deleteCartItem(userId, cartId);
        return Result.success();
    }

    /**
     * 清空购物车
     */
    @DeleteMapping("/clear")
    public Result<Void> clearCart() {
        // TODO: 从Token中获取用户ID
        Long userId = 1L;
        cartService.clearCart(userId);
        return Result.success();
    }
}
