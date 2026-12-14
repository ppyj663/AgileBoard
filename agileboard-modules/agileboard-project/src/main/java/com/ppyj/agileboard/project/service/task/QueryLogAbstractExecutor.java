package com.ppyj.agileboard.project.service.task;

import com.ppyj.agileboard.project.domain.vo.project.log.ProjectLogVO;

import java.util.List;

/**
 * @author ppyj
 * @date 2023-01-09 16:21
 */
public abstract class QueryLogAbstractExecutor {

    public abstract List<ProjectLogVO> query(String taskId);
}
