package com.dev_Joao.menu_service.repository;

import com.dev_Joao.menu_service.entity.Image;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;

public interface ImageRepository extends JpaRepository<Image, Long> {
    Image
    findByUrl(String url);

    Image findByFileName(String fileName);

    Image findByCreationDate(LocalDateTime creationDate);
}
