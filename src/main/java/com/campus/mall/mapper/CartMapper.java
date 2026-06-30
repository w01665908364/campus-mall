/**
 * 购物车 Mapper 接口
 * 
 * @author 王浩
 */
package com.campus.mall.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.campus.mall.entity.Cart;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 购物车Mapper接口
 */
@Mapper
public interface CartMapper extends BaseMapper<Cart> {

    /**
     * 根据用户ID查询购物车列表
     * 
     * @param userId 用户ID
     * @return 购物车列表
     */
    List<Cart> selectByUserId(@Param("userId") Long userId);
}
