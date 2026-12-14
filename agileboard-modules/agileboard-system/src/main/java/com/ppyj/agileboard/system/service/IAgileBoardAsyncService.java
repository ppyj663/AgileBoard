package com.ppyj.agileboard.system.service;

import com.ppyj.agileboard.system.domain.AgileBoardAsync;

import javax.servlet.http.HttpServletResponse;
import java.util.List;

/**
 * 异步任务管理 服务层
 *
 * @author ppyj
 */
public interface IAgileBoardAsyncService {

    /**
     * 创建异步任务记录
     *
     * @param asyncName 异步任务名
     * @param asyncType 异步任务类型
     * @param createBy  创建者
     * @return id
     */
    AgileBoardAsync addAsyncJob(String asyncName, String asyncType, String createBy);

    /**
     * 更新任务状态
     * @param agileboardAsync 任务信息
     */
    void updateAsyncJob(AgileBoardAsync agileboardAsync);


    /**
     * 查询异步任务信息
     * @param agileboardAsync
     * @return {@link List}<{@link AgileBoardAsync}>
     */
    List<AgileBoardAsync> list(AgileBoardAsync agileboardAsync);

    /**
     * 查询单条异步任务信息
     * @param id id
     * @return {@link List}<{@link AgileBoardAsync}>
     */
    AgileBoardAsync load(String id);

    /**
     * 删除
     * @param ids ids
     */
    void delete(String[] ids);



    void downloadFile(String id, String user, HttpServletResponse response);
}
