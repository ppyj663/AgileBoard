package com.ppyj.agileboard.project.service.file;

import com.ppyj.agileboard.base.core.config.AgileBoardConfig;
import com.ppyj.agileboard.base.core.core.domain.model.LoginUser;
import com.ppyj.agileboard.base.core.exception.ServiceException;
import com.ppyj.agileboard.base.core.utils.file.MimeTypeUtils;
import com.ppyj.agileboard.project.domain.Project;
import com.ppyj.agileboard.project.domain.vo.project.file.FileVO;
import com.ppyj.agileboard.project.mapper.ProjectMapper;
import com.ppyj.agileboard.project.utils.ProjectFileUtil;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

/**
 * @author ppyj
 * @date 2023-01-09 09:37
 */
@Service("uploadCoverFileExecutor")
@Slf4j
public class UploadCoverFileExecutor extends UploadAbstractExecutor {
    @Autowired
    private ProjectMapper projectMapper;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public FileVO upload(LoginUser user, MultipartFile file, String id) throws Exception {
        log.info("封面上传的项目id:{}", id);
        String coverPath = ProjectFileUtil.uploadProjectFile(AgileBoardConfig.getProjectCoverPath(), file, MimeTypeUtils.DEFAULT_ALLOWED_EXTENSION);
        if (StringUtils.isBlank(coverPath)) {
            throw new ServiceException("上传文件异常，请联系管理员");
        }
        Project project = projectMapper.selectById(id);
        project.setCover(coverPath);
        projectMapper.updateById(project);
        FileVO fileVO = new FileVO();
        fileVO.setFileUrl(coverPath);
        fileVO.setFileName(file.getOriginalFilename());
        return fileVO;
    }
}
