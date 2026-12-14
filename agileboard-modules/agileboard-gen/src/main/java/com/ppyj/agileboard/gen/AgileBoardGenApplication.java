package com.ppyj.agileboard.gen;

import com.ppyj.agileboard.base.security.annotation.EnableCustomConfig;
import com.ppyj.agileboard.base.security.annotation.EnablePmFeignClients;
import com.ppyj.agileboard.base.swagger.annotation.EnableCustomSwagger2;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * @author ppyj
 * @description 代码生成
 * @create 2024-04-25-14:18
 */
@EnableCustomConfig
@EnablePmFeignClients
@EnableCustomSwagger2
@SpringBootApplication
public class AgileBoardGenApplication {
    public static void main(String[] args) {
        SpringApplication.run(AgileBoardGenApplication.class, args);
    }
}