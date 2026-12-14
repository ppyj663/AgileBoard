package com.ppyj.agileboard.monitor;

import de.codecentric.boot.admin.server.config.EnableAdminServer;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.context.config.annotation.RefreshScope;

/**
 * @author ppyj
 * @description 监控中心
 * @create 2024-05-16-16:22
 */
@EnableAdminServer
@SpringBootApplication
@RefreshScope
public class AgileBoardMonitorApplication {
    public static void main(String[] args) {
        SpringApplication.run(AgileBoardMonitorApplication.class, args);
    }
}