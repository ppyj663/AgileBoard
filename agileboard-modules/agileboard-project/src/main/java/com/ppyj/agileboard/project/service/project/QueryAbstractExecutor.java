package com.ppyj.agileboard.project.service.project;

import com.ppyj.agileboard.project.domain.vo.project.ProjectReqVO;
import com.ppyj.agileboard.project.domain.vo.project.ProjectResVO;

import java.util.List;

/**
 * @author ppyj
 * @date 2023-01-09 11:41
 */
public abstract class QueryAbstractExecutor {
    public abstract List<ProjectResVO> query(ProjectReqVO projectReqVO);
}
