package com.ppyj.agileboard.workflow.service;

import com.ppyj.agileboard.base.core.core.domain.PageQuery;
import com.ppyj.agileboard.base.core.core.page.Table2DataInfo;
import com.ppyj.agileboard.workflow.core.domain.ProcessQuery;
import com.ppyj.agileboard.workflow.domain.WfMaterialsScrappedProcess;
import com.ppyj.agileboard.base.core.core.domain.entity.WfTaskProcess;
import com.ppyj.agileboard.base.core.core.domain.dto.ApprovalSetDTO;
import com.ppyj.agileboard.workflow.domain.dto.MaterialsApprovalSetDTO;
import com.ppyj.agileboard.workflow.domain.vo.MaterialsApprovalSetVO;
import com.ppyj.agileboard.workflow.domain.vo.WfDeployVo;

import java.util.List;

/**
 * @author ppyj
 * @createTime 2022/6/30 9:03
 */
public interface IWfDeployService {

    Table2DataInfo<WfDeployVo> queryPageList(ProcessQuery processQuery, PageQuery pageQuery);

    Table2DataInfo<WfDeployVo> queryPublishList(String processKey, PageQuery pageQuery);

    void updateState(String definitionId, String stateCode);

    String queryBpmnXmlById(String definitionId);

    void deleteByIds(List<String> deployIds);

    void approvalSet(MaterialsApprovalSetDTO approvalSetDTO, String type);
    MaterialsApprovalSetVO queryApprovalSet(String type, String taskId);
    boolean updateApprovalSet(ApprovalSetDTO approvalSetDTO, String type);
    boolean updateApprovalSet2(ApprovalSetDTO approvalSetDTO, String type);
    boolean insertApprovalSet();
    WfTaskProcess insertWfTaskProcess(String extraId, String type, String approved, String definitionId, String deploymentId);
    boolean insertOrUpdateApprovalSet(String extraId, String type, String approved, String definitionId, String deploymentId);
    List<WfMaterialsScrappedProcess> insertScrappedProcess(List<String> ids, MaterialsApprovalSetVO materialsApprovalSetVO);
    List<WfTaskProcess> selectList(List<String> taskId);
    List<WfTaskProcess> selectWfTaskProcessList(List<String> extraId, String type);
    void updateProviderApproval(String providerId);
    List<WfMaterialsScrappedProcess> selectScrappedList(List<String> ids);
}
