package com.ppyj.agileboard.project.service.file;

import com.ppyj.agileboard.base.core.core.domain.model.LoginUser;
import com.ppyj.agileboard.project.domain.vo.project.file.FileVO;
import org.springframework.web.multipart.MultipartFile;

/**
 * @author ppyj
 * @date 2023-01-03 17:22
 */
public abstract class UploadAbstractExecutor {
    public abstract FileVO upload(LoginUser user, MultipartFile file, String id) throws Exception;
}
