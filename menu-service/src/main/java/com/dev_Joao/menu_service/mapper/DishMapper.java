package com.dev_Joao.menu_service.mapper;

import com.dev_Joao.menu_service.dto.DishDTO;
import com.dev_Joao.menu_service.entity.Dish;
import com.dev_Joao.menu_service.request.DishPostRequest;
import com.dev_Joao.menu_service.request.DishPutRequest;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

import java.util.List;

@Mapper(unmappedTargetPolicy = ReportingPolicy.IGNORE, componentModel = "spring", builder = @org.mapstruct.Builder(buildMethod = "build"))
public interface DishMapper {
    List<DishDTO> listDishToListDishDTO(List<Dish> dishes);

    DishDTO dishToDishDTO(Dish dish);

    Dish dishDTOToDish(DishDTO dishDTO);

    Dish dishPutRequestToDish(DishPutRequest dishPutRequest);

    Dish dishPostRequestToDish(DishPostRequest dishPostRequest);
}
