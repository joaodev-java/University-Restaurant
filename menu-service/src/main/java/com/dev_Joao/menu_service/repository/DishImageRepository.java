package com.dev_Joao.menu_service.repository;

import com.dev_Joao.menu_service.entity.DishImage;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface DishImageRepository extends JpaRepository<DishImage, Long> {
    List<DishImage> findByDish_Name(String dishName);

    List<DishImage> findByImage_FileName(String imageFileName);
}
