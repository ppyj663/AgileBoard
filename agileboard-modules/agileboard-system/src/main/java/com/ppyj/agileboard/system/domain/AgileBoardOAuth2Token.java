package com.ppyj.agileboard.system.domain;

import lombok.Data;

/**
 * OAuth2 用于客户端请求接口的token
 * @author ppyj
 * @date 2024/01/10
 */
@Data
public class AgileBoardOAuth2Token {

    public AgileBoardOAuth2Token(){
        this.token_type = "bearer";
        this.scope = "profile";
    }

    /**
     * token
     */
    String access_token;

    /**
     * token 类型
     */
    String token_type;

    /**
     * token 可用的范围
     */
    String scope;


}
