package com.ppyj.agileboard.project;

import com.ppyj.agileboard.base.security.annotation.EnableCustomConfig;
import com.ppyj.agileboard.base.security.annotation.EnablePmFeignClients;
import com.ppyj.agileboard.base.swagger.annotation.EnableCustomSwagger2;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * @author ppyj
 * @description 项目管理模块
 * @create 2024-04-25-17:23
 */
@EnableCustomConfig
@EnablePmFeignClients
@EnableCustomSwagger2
@SpringBootApplication
public class AgileBoardProjectApplication {
    public static void main(String[] args) {
        SpringApplication.run(AgileBoardProjectApplication.class, args);
    }
}