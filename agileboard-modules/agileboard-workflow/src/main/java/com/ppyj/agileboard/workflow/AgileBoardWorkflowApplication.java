package com.ppyj.agileboard.workflow;

import com.ppyj.agileboard.base.security.annotation.EnableCustomConfig;
import com.ppyj.agileboard.base.security.annotation.EnableDistributedLock;
import com.ppyj.agileboard.base.security.annotation.EnablePmFeignClients;
import com.ppyj.agileboard.base.swagger.annotation.EnableCustomSwagger2;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * @author ppyj
 * @description 工作流服务
 * @create 2024-04-25-17:45
 */
@EnableCustomConfig
@EnablePmFeignClients
@EnableCustomSwagger2
@EnableDistributedLock // 启用Redisson分布式锁
@SpringBootApplication
public class AgileBoardWorkflowApplication {
    public static void main(String[] args) {
        SpringApplication.run(AgileBoardWorkflowApplication.class, args);
    }
}