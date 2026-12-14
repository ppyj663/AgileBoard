package com.ppyj.agileboard.gateway.service;


import com.ppyj.agileboard.base.core.core.domain.AjaxResult;
import com.ppyj.agileboard.base.core.exception.user.CaptchaException;

import java.io.IOException;

/**
 * 验证码处理
 *
 * @author ppyj
 */
public interface ValidateCodeService
{
    /**
     * 生成验证码
     */
    public AjaxResult createCaptcha() throws IOException, CaptchaException;

    /**
     * 校验验证码
     */
    public void checkCaptcha(String key, String value) throws CaptchaException;
}
