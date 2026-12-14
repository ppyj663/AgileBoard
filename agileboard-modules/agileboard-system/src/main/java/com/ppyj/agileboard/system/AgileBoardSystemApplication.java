package com.ppyj.agileboard.system;

import com.ppyj.agileboard.base.security.annotation.EnableCustomConfig;
import com.ppyj.agileboard.base.security.annotation.EnablePmFeignClients;
import com.ppyj.agileboard.base.swagger.annotation.EnableCustomSwagger2;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * @author ppyj
 * @description 系统模块
 * @create 2024-04-24-15:29
 */
@EnableCustomConfig
@EnablePmFeignClients
@EnableCustomSwagger2
@SpringBootApplication
public class AgileBoardSystemApplication {
    public static void main(String[] args) {
        SpringApplication.run(AgileBoardSystemApplication.class, args);
    }
}