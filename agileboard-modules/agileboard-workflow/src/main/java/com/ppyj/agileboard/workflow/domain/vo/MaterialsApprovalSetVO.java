package com.ppyj.agileboard.workflow.domain.vo;

import lombok.Data;

/**
 * @author ppyj
 * @date 2023-04-23 13:55
 */
@Data
public class MaterialsApprovalSetVO {

    private String type;
    private String approved;
    private String definitionId;
    private String deploymentId;
}
