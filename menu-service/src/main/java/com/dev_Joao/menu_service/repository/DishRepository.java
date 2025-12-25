package com.dev_Joao.menu_service.repository;
import com.dev_Joao.menu_service.entity.Dish;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface DishRepository extends JpaRepository<Dish, Long> {
    Dish findByName(String name);

    List<Dish> findByCalories(Integer calories);

}
