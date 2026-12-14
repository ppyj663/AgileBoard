package com.ppyj.agileboard.job;

import com.ppyj.agileboard.base.security.annotation.EnableCustomConfig;
import com.ppyj.agileboard.base.security.annotation.EnablePmFeignClients;
import com.ppyj.agileboard.base.swagger.annotation.EnableCustomSwagger2;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * @author ppyj
 * @description 定时任务
 * @create 2024-04-25-15:13
 */
@EnableCustomConfig
@EnablePmFeignClients
@EnableCustomSwagger2
@SpringBootApplication
public class AgileBoardJobApplication {
    public static void main(String[] args) {
        SpringApplication.run(AgileBoardJobApplication.class, args);
    }
}