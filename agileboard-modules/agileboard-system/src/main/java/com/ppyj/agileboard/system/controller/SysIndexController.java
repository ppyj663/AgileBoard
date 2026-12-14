package com.ppyj.agileboard.system.controller;

import com.ppyj.agileboard.base.core.config.AgileBoardConfig;
import com.ppyj.agileboard.base.core.utils.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 首页
 *
 * @author ppyj
 */
@RestController("/system/dashboard")
public class SysIndexController {
    /**
     * 系统基础配置
     */
    @Autowired
    private AgileBoardConfig agileBoardConfig;

    /**
     * 访问首页，提示语
     */
    @RequestMapping("/")
    public String index() {
        return StringUtils.format("欢迎使用 AgileBoard，当前版本：v{}，请通过前端地址访问。", agileBoardConfig.getName(), agileBoardConfig.getVersion());
    }
}
