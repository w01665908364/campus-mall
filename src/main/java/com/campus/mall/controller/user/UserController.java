/**
 * 用户控制器
 * 
 * @author 王浩
 * @description 用户端用户相关接口
 */
package com.campus.mall.controller.user;

import com.campus.mall.common.Result;
import com.campus.mall.dto.LoginDTO;
import com.campus.mall.dto.RegisterDTO;
import com.campus.mall.service.UserService;
import com.campus.mall.vo.UserLoginVO;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

/**
 * 用户端 - 用户控制器
 */
@RestController
@RequestMapping("/api/user")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    /**
     * 用户登录
     */
    @PostMapping("/login")
    public Result<UserLoginVO> login(@RequestBody @Validated LoginDTO dto) {
        return Result.success(userService.login(dto));
    }

    /**
     * 用户注册
     */
    @PostMapping("/register")
    public Result<Void> register(@RequestBody @Validated RegisterDTO dto) {
        userService.register(dto);
        return Result.success();
    }

    /**
     * 获取当前用户信息
     */
    @GetMapping("/info")
    public Result<?> getUserInfo(@RequestHeader(value = "Authorization", required = false) String token) {
        // TODO: 从Token中获取用户ID
        return Result.success();
    }

    /**
     * 修改用户信息
     */
    @PutMapping("/info")
    public Result<Void> updateUserInfo() {
        return Result.success();
    }

    /**
     * 修改密码
     */
    @PutMapping("/password")
    public Result<Void> changePassword() {
        return Result.success();
    }
}
