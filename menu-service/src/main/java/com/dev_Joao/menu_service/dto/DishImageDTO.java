package com.dev_Joao.menu_service.dto;

import com.dev_Joao.menu_service.entity.Dish;
import com.dev_Joao.menu_service.entity.Image;

public record DishImageDTO(DishDTO dish, ImageDTO image) {
}
