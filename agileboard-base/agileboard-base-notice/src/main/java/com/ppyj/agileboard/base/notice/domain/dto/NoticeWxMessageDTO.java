package com.ppyj.agileboard.base.notice.domain.dto;

import com.ppyj.agileboard.base.notice.domain.entity.WxMessage;
import lombok.Data;

/**
 * 提醒消息
 * TODO: 2023/2/27 此类的变量名为匹配微信接口使用按下划命名，后期安排优化
 * @author ppyj
 */
@Data
public class NoticeWxMessageDTO extends WxMessage {

    /**
     * 卡片模板
     * */
    private TextCardDTO textcard;

}
