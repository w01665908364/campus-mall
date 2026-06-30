/**
 * 分页结果封装类
 * 
 * @author 王浩
 * @description 统一分页响应格式
 */
package com.campus.mall.common;

import com.baomidou.mybatisplus.core.metadata.IPage;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.List;

/**
 * 分页结果封装
 * 
 * @param <T> 数据类型
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class PageResult<T> implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 状态码 */
    private Integer code;

    /** 响应消息 */
    private String message;

    /** 总记录数 */
    private Long total;

    /** 当前页码 */
    private Long current;

    /** 每页记录数 */
    private Long size;

    /** 总页数 */
    private Long pages;

    /** 数据列表 */
    private List<T> records;

    /**
     * 成功响应（无数据）
     */
    public static <T> PageResult<T> success() {
        return new PageResult<>(ResultCode.SUCCESS.getCode(), ResultCode.SUCCESS.getMessage(), 
                0L, 1L, 10L, 0L, null);
    }

    /**
     * 成功响应（带分页数据）
     * 
     * @param page MyBatis-Plus分页对象
     */
    public static <T> PageResult<T> success(IPage<T> page) {
        return new PageResult<>(
                ResultCode.SUCCESS.getCode(),
                ResultCode.SUCCESS.getMessage(),
                page.getTotal(),
                page.getCurrent(),
                page.getSize(),
                page.getPages(),
                page.getRecords()
        );
    }

    /**
     * 成功响应（带自定义数据）
     * 
     * @param total   总记录数
     * @param records 数据列表
     */
    public static <T> PageResult<T> success(Long total, List<T> records) {
        if (records == null || records.isEmpty()) {
            return new PageResult<>(ResultCode.SUCCESS.getCode(), ResultCode.SUCCESS.getMessage(), 
                    total, 1L, 10L, 0L, records);
        }
        long size = records.size();
        long pages = (total + size - 1) / size;
        return new PageResult<>(ResultCode.SUCCESS.getCode(), ResultCode.SUCCESS.getMessage(), 
                total, 1L, size, pages, records);
    }

    /**
     * 构建分页结果
     * 
     * @param current  当前页码
     * @param size     每页记录数
     * @param total    总记录数
     * @param records  数据列表
     */
    public static <T> PageResult<T> build(Long current, Long size, Long total, List<T> records) {
        long pages = (total + size - 1) / size;
        return new PageResult<>(ResultCode.SUCCESS.getCode(), ResultCode.SUCCESS.getMessage(), 
                total, current, size, pages, records);
    }

    /**
     * 失败响应
     * 
     * @param message 错误消息
     */
    public static <T> PageResult<T> error(String message) {
        return new PageResult<>(ResultCode.FAILED.getCode(), message, 0L, 1L, 10L, 0L, null);
    }

    /**
     * 失败响应
     * 
     * @param resultCode 响应状态码
     */
    public static <T> PageResult<T> error(ResultCode resultCode) {
        return new PageResult<>(resultCode.getCode(), resultCode.getMessage(), 0L, 1L, 10L, 0L, null);
    }
}
