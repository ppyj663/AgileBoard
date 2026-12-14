package com.ppyj.agileboard.system.service.impl;


import cn.hutool.core.util.ObjectUtil;
import cn.hutool.log.LogFactory;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.ppyj.agileboard.base.core.utils.file.FileUtils;
import com.ppyj.agileboard.system.domain.AgileBoardAsync;
import com.ppyj.agileboard.system.mapper.AgileBoardAsyncMapper;
import com.ppyj.agileboard.system.service.IAgileBoardAsyncService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.servlet.http.HttpServletResponse;
import java.io.File;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.Date;
import java.util.List;

@Service
public class AgileBoardAsyncServiceImpl implements IAgileBoardAsyncService {

    @Autowired
    AgileBoardAsyncMapper agileboardAsyncMapper;

    /**
     * 创建异步任务记录
     *
     * @param asyncName 异步任务名
     * @param asyncType 异步任务类型
     * @param createBy  创建者
     */
    @Override
    public AgileBoardAsync addAsyncJob(String asyncName, String asyncType, String createBy) {
        AgileBoardAsync agileboardAsync = new AgileBoardAsync(asyncName,asyncType,createBy);
        agileboardAsyncMapper.insert(agileboardAsync);
        return agileboardAsync;
    }

    /**
     * 更新任务状态
     *
     * @param agileboardAsync 任务信息
     */
    @Override
    public void updateAsyncJob(AgileBoardAsync agileboardAsync) {
        agileboardAsync.setUpdateTime(new Date());
        agileboardAsyncMapper.updateById(agileboardAsync);
    }

    /**
     * 查询异步任务信息
     *
     * @param agileboardAsync
     * @return {@link List}<{@link AgileBoardAsync}>
     */
    @Override
    public List<AgileBoardAsync> list(AgileBoardAsync agileboardAsync) {
        agileboardAsync.setAsyncLog(null);
        QueryWrapper<AgileBoardAsync> queryWrapper = new QueryWrapper<>();
        // 如果 asyncName 字段不为空，则添加模糊查询条件
        if (agileboardAsync.getAsyncName() != null && !agileboardAsync.getAsyncName().isEmpty()) {
            // 添加模糊查询条件
            queryWrapper.like("async_name", "%"+ agileboardAsync.getAsyncName()+"%");
        }
        if (agileboardAsync.getAsyncType() != null && !agileboardAsync.getAsyncType().isEmpty()) {
            // 添加精确查询条件
            queryWrapper.eq("async_type", agileboardAsync.getAsyncType());
        }
        if (agileboardAsync.getAsyncStatus() != null) {
            // 添加精确查询条件
            queryWrapper.eq("async_status", agileboardAsync.getAsyncStatus());
        }
        if (agileboardAsync.getCreateBy() != null && !agileboardAsync.getCreateBy().isEmpty()) {
            // 添加精确查询条件
            queryWrapper.eq("create_by", agileboardAsync.getCreateBy());
        }
        if (agileboardAsync.getId() != null && !agileboardAsync.getId().isEmpty()) {
            // 添加精确查询条件
            queryWrapper.eq("id", agileboardAsync.getId());
        }
        queryWrapper.orderByDesc("update_time"); // 添加根据 updateTime 字段的倒序排序
        // 查询所有记录
        return agileboardAsyncMapper.selectList(queryWrapper);
    }

    /**
     * 查询单条异步任务信息
     *
     * @param id id
     * @return {@link List}<{@link AgileBoardAsync}>
     */
    @Override
    public AgileBoardAsync load(String id) {
        AgileBoardAsync agileboardAsync = new AgileBoardAsync();
        agileboardAsync.setId(id);
        List<AgileBoardAsync> agileboardAsyncs = list(agileboardAsync);
        if (!agileboardAsyncs.isEmpty()){
            return agileboardAsyncs.get(0);
        }else {
            return null;
        }
    }


    /**
     * 删除
     * @param ids ids
     */
    @Transactional
    @Override
    public void delete(String[] ids) {
        for (String id:ids){
            AgileBoardAsync agileboardAsync = new AgileBoardAsync();
            agileboardAsync.setId(id);
            delete(agileboardAsync);
        }
    }

    /**
     * 下载附件
     *
     * @param id       任务id
     * @param response Http
     */
    @Override
    public void downloadFile(String id, String user, HttpServletResponse response) {
        AgileBoardAsync agileboardAsync = load(id);
        if (agileboardAsync ==null){
            throw new RuntimeException("不存在的任务");
        }else if (agileboardAsync.getFile()==null|| agileboardAsync.getFile().isEmpty()){
            throw new RuntimeException("不存在的附件");
        }else if (!agileboardAsync.getCreateBy().equals(user)){
            throw new RuntimeException("非法操作");
        }else {
            // 单文件下载
            try {
                FileUtils.setAttachmentResponseHeader(response, agileboardAsync.getFile());
                FileUtils.writeBytes(agileboardAsync.getFile(), response);
            } catch (UnsupportedEncodingException e) {
                LogFactory.get().error(e);
                throw new RuntimeException(e);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
    }

    private void delete(AgileBoardAsync agileboardAsync) {
        agileboardAsync = agileboardAsyncMapper.selectById(agileboardAsync.getId());

        if (agileboardAsync ==null){
            return;
        }

        if (agileboardAsync.getAsyncStatus()==0){
            throw new RuntimeException("任务进行中禁止删除");
        }

        // 文件路径
        String filePath = agileboardAsync.getFile();
        if (ObjectUtil.isNotEmpty(filePath)){
            // 删除文件
            boolean result = new File(filePath).delete();

            if (result) {
                LogFactory.get().info("任务["+ agileboardAsync.getId()+"]文件已被成功删除");
            } else {
                LogFactory.get().warn("任务["+ agileboardAsync.getId()+"]文件删除失败，可能文件不存在或无法删除");
            }
        }
        agileboardAsyncMapper.deleteById(agileboardAsync);
    }

}
