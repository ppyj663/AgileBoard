package com.ppyj.agileboard.project.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.ppyj.agileboard.project.domain.vo.project.ProjectVO;
import com.ppyj.agileboard.project.domain.ProjectCollection;

/**
 * @author ppyj
 * @date 2022-12-15 16:34
 */
public interface ProjectCollectionService extends IService<ProjectCollection> {

    /**
     * 收藏项目
     * @param projectVO
     * @return
     */
    int collectProject(ProjectVO projectVO);
    /**
     * 取消收藏项目
     * @param projectVO
     * @return
     */
    int cancelCollectProject(ProjectVO projectVO);

}
