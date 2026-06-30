/**
 * 通用工具类
 * 
 * @author 王浩
 * @description 项目中常用的工具方法集合
 */
package com.campus.mall.utils;

import java.util.regex.Pattern;

/**
 * 通用工具类
 */
public class CommonUtils {

    // ==================== 字符串工具 ====================

    /**
     * 判断字符串是否为空
     */
    public static boolean isEmpty(String str) {
        return str == null || str.trim().isEmpty();
    }

    /**
     * 判断字符串是否不为空
     */
    public static boolean isNotEmpty(String str) {
        return !isEmpty(str);
    }

    /**
     * 字符串脱敏（手机号）
     * 如：138****5678
     */
    public static String maskPhone(String phone) {
        if (isEmpty(phone) || phone.length() < 11) {
            return phone;
        }
        return phone.substring(0, 3) + "****" + phone.substring(7);
    }

    /**
     * 字符串脱敏（邮箱）
     * 如：t***@163.com
     */
    public static String maskEmail(String email) {
        if (isEmpty(email) || !email.contains("@")) {
            return email;
        }
        String[] parts = email.split("@");
        if (parts[0].length() <= 1) {
            return email;
        }
        return parts[0].charAt(0) + "***@" + parts[1];
    }

    // ==================== 验证工具 ====================

    /**
     * 验证手机号格式
     */
    public static boolean isValidPhone(String phone) {
        if (isEmpty(phone)) {
            return false;
        }
        String regex = "^1[3-9]\\d{9}$";
        return Pattern.matches(regex, phone);
    }

    /**
     * 验证邮箱格式
     */
    public static boolean isValidEmail(String email) {
        if (isEmpty(email)) {
            return false;
        }
        String regex = "^[a-zA-Z0-9_-]+@[a-zA-Z0-9_-]+(\\.[a-zA-Z0-9_-]+)+$";
        return Pattern.matches(regex, email);
    }

    /**
     * 验证学号格式（6-10位数字）
     */
    public static boolean isValidStudentNo(String studentNo) {
        if (isEmpty(studentNo)) {
            return false;
        }
        String regex = "^\\d{6,10}$";
        return Pattern.matches(regex, studentNo);
    }
}
