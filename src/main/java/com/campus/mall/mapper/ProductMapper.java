/**
 * 商品 Mapper 接口
 * 
 * @author 王浩
 */
package com.campus.mall.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.campus.mall.entity.Product;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.Map;

/**
 * 商品Mapper接口
 */
@Mapper
public interface ProductMapper extends BaseMapper<Product> {

    /**
     * 分页查询商品列表
     * 
     * @param page       分页参数
     * @param params     查询参数
     * @return 分页结果
     */
    IPage<Product> selectProductPage(Page<Product> page, @Param("params") Map<String, Object> params);
}
