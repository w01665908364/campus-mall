/**
 * 商品控制器
 * 
 * @author 王浩
 * @description 用户端商品相关接口
 */
package com.campus.mall.controller.user;

import com.campus.mall.common.PageResult;
import com.campus.mall.common.Result;
import com.campus.mall.dto.ProductPageDTO;
import com.campus.mall.entity.Product;
import com.campus.mall.service.ProductService;
import com.campus.mall.vo.ProductDetailVO;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 用户端 - 商品控制器
 */
@RestController
@RequestMapping("/api/product")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    /**
     * 分页查询商品列表
     */
    @GetMapping("/list")
    public Result<PageResult<Product>> getProductPage(ProductPageDTO dto) {
        return Result.success(PageResult.success(productService.getProductPage(dto)));
    }

    /**
     * 获取商品详情
     */
    @GetMapping("/{id}")
    public Result<ProductDetailVO> getProductDetail(@PathVariable Long id) {
        return Result.success(productService.getProductDetail(id));
    }

    /**
     * 获取热门商品
     */
    @GetMapping("/hot")
    public Result<List<Product>> getHotProducts(@RequestParam(defaultValue = "10") Integer limit) {
        return Result.success(productService.getHotProducts(limit));
    }

    /**
     * 获取新品商品
     */
    @GetMapping("/new")
    public Result<List<Product>> getNewProducts(@RequestParam(defaultValue = "10") Integer limit) {
        return Result.success(productService.getNewProducts(limit));
    }

    /**
     * 获取分类商品
     */
    @GetMapping("/category/{categoryId}")
    public Result<PageResult<Product>> getProductsByCategory(
            @PathVariable Long categoryId,
            @RequestParam(defaultValue = "1") Long current,
            @RequestParam(defaultValue = "10") Long size) {
        ProductPageDTO dto = new ProductPageDTO();
        dto.setCategoryId(categoryId);
        dto.setCurrent(current);
        dto.setSize(size);
        return Result.success(PageResult.success(productService.getProductPage(dto)));
    }
}
