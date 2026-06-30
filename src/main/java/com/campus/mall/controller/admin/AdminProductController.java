/**
 * 管理员商品控制器
 * 
 * @author 王浩
 * @description 管理端商品管理相关接口
 */
package com.campus.mall.controller.admin;

import com.campus.mall.common.PageResult;
import com.campus.mall.common.Result;
import com.campus.mall.dto.ProductPageDTO;
import com.campus.mall.entity.Product;
import com.campus.mall.service.ProductService;
import com.campus.mall.vo.ProductDetailVO;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

/**
 * 管理端 - 商品控制器
 */
@RestController
@RequestMapping("/admin/product")
@RequiredArgsConstructor
public class AdminProductController {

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
    public Result<ProductDetailVO> getProduct(@PathVariable Long id) {
        return Result.success(productService.getProductDetail(id));
    }

    /**
     * 添加商品
     */
    @PostMapping("/add")
    public Result<Void> addProduct(@RequestBody @Validated Product product) {
        productService.addProduct(product);
        return Result.success();
    }

    /**
     * 更新商品
     */
    @PutMapping("/update")
    public Result<Void> updateProduct(@RequestBody @Validated Product product) {
        productService.updateProduct(product);
        return Result.success();
    }

    /**
     * 删除商品
     */
    @DeleteMapping("/{id}")
    public Result<Void> deleteProduct(@PathVariable Long id) {
        productService.deleteProduct(id);
        return Result.success();
    }

    /**
     * 更新商品状态（上架/下架）
     */
    @PutMapping("/{id}/status")
    public Result<Void> updateProductStatus(
            @PathVariable Long id,
            @RequestParam Integer status) {
        productService.updateProductStatus(id, status);
        return Result.success();
    }
}
