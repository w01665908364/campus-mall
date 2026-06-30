/**
 * 响应状态码枚举
 * 
 * @author 王浩
 * @description 统一响应状态码定义
 */
package com.campus.mall.common;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 响应状态码枚举类
 */
@Getter
@AllArgsConstructor
public enum ResultCode {

    /* 成功状态码 */
    SUCCESS(200, "操作成功"),

    /* 参数错误：1xxx */
    PARAM_IS_INVALID(1001, "参数无效"),
    PARAM_IS_BLANK(1002, "参数为空"),
    PARAM_TYPE_ERROR(1003, "参数类型错误"),
    PARAM_NOT_COMPLETE(1004, "参数缺失"),

    /* 用户错误：2xxx */
    USER_NOT_LOGIN(2001, "用户未登录"),
    USER_LOGIN_ERROR(2002, "账号或密码错误"),
    USER_ACCOUNT_FORBIDDEN(2003, "账号已被禁用"),
    USER_NOT_EXIST(2004, "用户不存在"),
    USER_HAS_EXISTED(2005, "用户已存在"),
    USER_PASSWORD_ERROR(2006, "密码错误"),
    USER_PASSWORD_NOT_MATCH(2007, "两次输入密码不一致"),
    USER_EMAIL_HAS_EXISTED(2008, "邮箱已被注册"),
    USER_PHONE_HAS_EXISTED(2009, "手机号已被注册"),

    /* 权限错误：3xxx */
    PERMISSION_NO_ACCESS(3001, "无访问权限"),
    PERMISSION_TOKEN_EXPIRED(3002, "token已过期"),
    PERMISSION_TOKEN_INVALID(3003, "token无效"),
    PERMISSION_NO_PERMISSION(3004, "没有权限"),

    /* 业务错误：4xxx */
    BUSINESS_ERROR(4001, "业务处理异常"),
    
    /* 数据错误：5xxx */
    DATA_NOT_FOUND(5001, "数据不存在"),
    DATA_HAS_EXISTED(5002, "数据已存在"),
    DATA_IS_EMPTY(5003, "数据为空"),

    /* 订单错误：6xxx */
    ORDER_NOT_FOUND(6001, "订单不存在"),
    ORDER_STATUS_ERROR(6002, "订单状态异常"),
    ORDER_PRICE_ERROR(6003, "订单价格异常"),
    ORDER_CREATE_FAILED(6004, "订单创建失败"),
    ORDER_PAY_FAILED(6005, "订单支付失败"),

    /* 商品错误：7xxx */
    PRODUCT_NOT_FOUND(7001, "商品不存在"),
    PRODUCT_STOCK_NOT_ENOUGH(7002, "商品库存不足"),
    PRODUCT_OFF_SHELF(7003, "商品已下架"),
    PRODUCT_PRICE_ERROR(7004, "商品价格异常"),

    /* 购物车错误：8xxx */
    CART_IS_EMPTY(8001, "购物车为空"),
    CART_ITEM_NOT_FOUND(8002, "购物车商品不存在"),

    /* 系统错误：9xxx */
    SYSTEM_ERROR(9001, "系统异常"),
    SYSTEM_BUSY(9002, "系统繁忙，请稍后重试"),
    SYSTEM_OUT_OF_SERVICE(9003, "系统维护中，请稍后重试"),

    /* 失败状态码 */
    FAILED(500, "操作失败");

    /** 状态码 */
    private final Integer code;

    /** 状态消息 */
    private final String message;
}
