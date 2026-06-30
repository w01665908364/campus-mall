/**
 * 校园文创商城 - 启动类
 * 
 * @author 王浩
 * @description 高校校园文创主题商城系统启动入口
 */
package com.campus.mall;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.campus.mall.mapper")
public class CampusMallApplication {

    public static void main(String[] args) {
        SpringApplication.run(CampusMallApplication.class, args);
        System.out.println("=============================================");
        System.out.println("  校园文创商城系统启动成功！");
        System.out.println("  访问地址: http://localhost:8080");
        System.out.println("  API文档: http://localhost:8080/swagger-ui/index.html");
        System.out.println("=============================================");
    }
}
