/**
 * 订单号生成工具
 * 
 * @author 王浩
 * @description 生成唯一订单号
 */
package com.campus.mall.utils;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * 订单号生成工具类
 * 
 * 订单号格式：yyyyMMddHHmmss + 随机数 + 原子递增数
 * 示例：20240101120000123456
 */
public class OrderNoGenerator {

    /** 日期时间格式 */
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyyMMddHHmmss");

    /** 原子递增数 */
    private static final AtomicInteger SEQUENCE = new AtomicInteger(1000);

    /**
     * 生成订单号
     * 
     * @return 订单号字符串
     */
    public static synchronized String generate() {
        // 获取当前时间
        String dateTime = LocalDateTime.now().format(FORMATTER);
        
        // 获取并递增序列号
        int seq = SEQUENCE.getAndIncrement();
        if (seq > 9999) {
            SEQUENCE.set(1000);
            seq = SEQUENCE.getAndIncrement();
        }
        
        // 生成4位随机数
        int random = (int) (Math.random() * 10000);
        
        return dateTime + String.format("%04d", seq) + String.format("%04d", random);
    }

    /**
     * 生成带前缀的订单号
     * 
     * @param prefix 前缀（如：ORD、PAY等）
     * @return 订单号字符串
     */
    public static String generateWithPrefix(String prefix) {
        return prefix + generate();
    }
}
