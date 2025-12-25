package com.dev_Joao.menu_service.service;

import com.dev_Joao.menu_service.storage.StorageService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;

@Service
@RequiredArgsConstructor
public class LocalStorageService implements StorageService {
    @Value("${app.filesdir}")
    private String ROOT_PATH;
    @Override
    public String uploadFile(MultipartFile file) throws IOException {
        String originalName = file.getOriginalFilename();
        String uniqueName = System.currentTimeMillis() + "_" + originalName;
        File uploadDir = new File(ROOT_PATH);
        if(!uploadDir.exists()){
            uploadDir.mkdirs();
        }
        File destFile = new File(uploadDir.getAbsoluteFile() + File.separator + uniqueName);
        file.transferTo(destFile);

        return ROOT_PATH + "/" + uniqueName;
    }

}
