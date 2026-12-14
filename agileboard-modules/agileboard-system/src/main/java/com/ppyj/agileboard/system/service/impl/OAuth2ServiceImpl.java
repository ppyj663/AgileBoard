package com.ppyj.agileboard.system.service.impl;

import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.ppyj.agileboard.base.core.config.redis.RedisService;
import com.ppyj.agileboard.base.core.core.domain.entity.SysUser;
import com.ppyj.agileboard.system.domain.AgileBoardOAuth2Agree;
import com.ppyj.agileboard.system.domain.AgileBoardOAuth2Client;
import com.ppyj.agileboard.system.domain.AgileBoardOAuth2User;
import com.ppyj.agileboard.system.mapper.AgileBoardOAuth2AgreeMapper;
import com.ppyj.agileboard.system.mapper.AgileBoardOAuth2ClientMapper;
import com.ppyj.agileboard.system.service.IOAuth2Service;
import com.ppyj.agileboard.system.service.ISysUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.concurrent.TimeUnit;

@Service
public class OAuth2ServiceImpl implements IOAuth2Service {

    @Autowired
    private AgileBoardOAuth2AgreeMapper agileboardOAuth2AgreeMapper;

    @Autowired
    private AgileBoardOAuth2ClientMapper agileboardOAuth2ClientMapper;

    @Autowired
    private RedisService redisService;

    @Autowired
    private ISysUserService iSysUserService;

    /**
     * redis中code作为key的前缀
     */
    private static final String CODE_TITLE = "auth2_code:";

    /**
     * redis中token作为key的前缀
     */
    private static final String TOKEN_TITLE = "auth2_token:";


    /**
     * 是否已被用户授权登录
     *
     * @param userId   用户id
     * @param clientId 客户端id
     * @return {@link Boolean}
     */
    @Override
    public Boolean isAgree(Long userId, String clientId) {

        QueryWrapper<AgileBoardOAuth2Agree> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("user_id", userId);
        queryWrapper.eq("client_id", clientId);

        // 数据库中如果有这个授权就返回true
        long count = agileboardOAuth2AgreeMapper.selectCount(queryWrapper);
        return count > 0;
    }

    /**
     * 允许授权登录
     *
     * @param userId   用户id
     * @param clientId 客户端id
     */
    @Override
    public void agree(Long userId, String clientId) {
        if (ObjectUtil.isNotEmpty(clientId)){
            AgileBoardOAuth2Agree agileboardOAuth2Agree = new AgileBoardOAuth2Agree();
            agileboardOAuth2Agree.setId(IdUtil.fastUUID());

            agileboardOAuth2Agree.setClientId(clientId);
            agileboardOAuth2Agree.setUserId(userId);

            agileboardOAuth2AgreeMapper.insert(agileboardOAuth2Agree);
        }else {
            throw new RuntimeException("ClientID can not null!");
        }
    }

    /**
     * 创建用于授权的用户code
     *
     * @param userId 用户id
     * @return {@link String}
     */
    @Override
    public String createCode(Long userId) {
        String code = IdUtil.simpleUUID();
        // 授权码1分钟过期
        redisService.setCacheObject(CODE_TITLE+code,userId,1, TimeUnit.MINUTES);
        return code;
    }

    /**
     * 创建用于授权的用户token
     *
     * @param code 用户code
     * @return {@link String}
     */
    @Override
    public String createToken(String code) {
        Long userId = redisService.getCacheObject(CODE_TITLE+code);
        // 清除code
        redisService.deleteObject(CODE_TITLE+code);
        if (ObjectUtil.isNotEmpty(userId)){
            String token = IdUtil.randomUUID();
            // token 15分钟过期
            redisService.setCacheObject(TOKEN_TITLE+token,userId,15, TimeUnit.MINUTES);
            return token;
        }else {
            return null;
        }
    }

    /**
     * 更加token获取用户信息
     * @param token token
     * @return {@link AgileBoardOAuth2User}
     */
    @Override
    public AgileBoardOAuth2User getUser(String token){
        Long userId = redisService.getCacheObject(TOKEN_TITLE+token);
        if (ObjectUtil.isNotEmpty(userId)){
            SysUser sysUser = iSysUserService.selectUserById(userId);
            AgileBoardOAuth2User agileboardOAuth2User = new AgileBoardOAuth2User();
            agileboardOAuth2User.setSub(sysUser.getUserName());
            agileboardOAuth2User.setName(sysUser.getNickName());
            agileboardOAuth2User.setPreferred_username(sysUser.getUserName());
            agileboardOAuth2User.setEmail(sysUser.getEmail());
            agileboardOAuth2User.setUpdated_at(sysUser.getCreateTime().toString());
            return agileboardOAuth2User;
        }else {
            return null;
        }
    }

    /**
     * 获取客户端logo
     *
     * @param clientId clientId
     * @return {@link AgileBoardOAuth2User}
     */
    @Override
    public AgileBoardOAuth2Client getClientInfo(String clientId) {

        QueryWrapper<AgileBoardOAuth2Client> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("client_id", clientId);
        AgileBoardOAuth2Client agileboardOAuth2Client =  agileboardOAuth2ClientMapper.selectOne(queryWrapper);
        if (ObjectUtil.isNotEmpty(agileboardOAuth2Client)){
            agileboardOAuth2Client.setClientSecret(null);
        }
        return agileboardOAuth2Client;
    }

    /**
     * 验证客户端的Secret
     *
     * @param clientId
     * @param clientSecret
     * @return {@link Boolean}
     */
    @Override
    public Boolean checkClientSecret(String clientId, String clientSecret) {

        QueryWrapper<AgileBoardOAuth2Client> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("client_id", clientId);
        return agileboardOAuth2ClientMapper.selectOne(queryWrapper).getClientSecret().equals(clientSecret);

    }
}
