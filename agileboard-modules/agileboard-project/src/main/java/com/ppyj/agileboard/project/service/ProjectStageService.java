package com.ppyj.agileboard.project.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.ppyj.agileboard.project.domain.vo.project.ProjectVO;
import com.ppyj.agileboard.project.domain.ProjectStage;
import com.ppyj.agileboard.project.domain.vo.project.stage.ProjectStageVO;

import java.util.List;

/**
 * @author ppyj
 * @date 2022-12-19 16:37
 */
public interface ProjectStageService extends IService<ProjectStage> {
    List<ProjectStageVO> list(ProjectVO projectVO);
    void delete(ProjectStageVO projectStageVO);
    void add(ProjectStageVO projectStageVO);
    void edit(ProjectStageVO projectStageVO);
    boolean selectTaskByStageId(String stageId);
}
