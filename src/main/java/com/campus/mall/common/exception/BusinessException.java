/**
 * 业务异常类
 * 
 * @author 王浩
 * @description 自定义业务异常，用于处理业务逻辑中的各种异常情况
 */
package com.campus.mall.common.exception;

import com.campus.mall.common.ResultCode;
import lombok.Getter;

/**
 * 业务异常
 * 
 * 当业务逻辑出现错误时抛出此异常，如：用户不存在、商品下架、库存不足等
 */
@Getter
public class BusinessException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    /** 错误码 */
    private final Integer code;

    /** 错误消息 */
    private final String message;

    /**
     * 使用 ResultCode 构造异常
     * 
     * @param resultCode 响应状态码
     */
    public BusinessException(ResultCode resultCode) {
        super(resultCode.getMessage());
        this.code = resultCode.getCode();
        this.message = resultCode.getMessage();
    }

    /**
     * 使用 ResultCode 和自定义消息构造异常
     * 
     * @param resultCode 响应状态码
     * @param message     自定义错误消息
     */
    public BusinessException(ResultCode resultCode, String message) {
        super(message);
        this.code = resultCode.getCode();
        this.message = message;
    }

    /**
     * 使用错误码和消息构造异常
     * 
     * @param code    错误码
     * @param message 错误消息
     */
    public BusinessException(Integer code, String message) {
        super(message);
        this.code = code;
        this.message = message;
    }

    /**
     * 使用 Throwable 构造异常
     * 
     * @param resultCode 响应状态码
     * @param cause       原始异常
     */
    public BusinessException(ResultCode resultCode, Throwable cause) {
        super(resultCode.getMessage(), cause);
        this.code = resultCode.getCode();
        this.message = resultCode.getMessage();
    }
}
