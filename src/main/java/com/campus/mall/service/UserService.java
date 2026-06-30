/**
 * 用户服务接口
 * 
 * @author 王浩
 */
package com.campus.mall.service;

import com.campus.mall.dto.LoginDTO;
import com.campus.mall.dto.RegisterDTO;
import com.campus.mall.entity.User;
import com.campus.mall.vo.UserLoginVO;

/**
 * 用户服务接口
 */
public interface UserService {

    /**
     * 用户登录
     * 
     * @param dto 登录参数
     * @return 登录结果
     */
    UserLoginVO login(LoginDTO dto);

    /**
     * 用户注册
     * 
     * @param dto 注册参数
     */
    void register(RegisterDTO dto);

    /**
     * 根据ID查询用户信息
     * 
     * @param userId 用户ID
     * @return 用户信息
     */
    User getUserById(Long userId);

    /**
     * 修改用户信息
     * 
     * @param user 用户信息
     */
    void updateUser(User user);

    /**
     * 修改密码
     * 
     * @param userId      用户ID
     * @param oldPassword 旧密码
     * @param newPassword 新密码
     */
    void changePassword(Long userId, String oldPassword, String newPassword);
}
