package com.dev_Joao.menu_service.mapper;

import com.dev_Joao.menu_service.dto.DishImageDTO;
import com.dev_Joao.menu_service.entity.DishImage;
import com.dev_Joao.menu_service.request.DishImagePostRequest;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

import java.util.List;

@Mapper(unmappedTargetPolicy = ReportingPolicy.IGNORE, componentModel = "spring")
public interface DishImageMapper {
    DishImageDTO dishImageToDishImageDTO(DishImage dishImage);
    List<DishImageDTO> dishImageListToDishImageDTOList(List<DishImage> dishImages);
    DishImage dishImagePostRequestToDishImage(DishImagePostRequest dishImagePostRequest);
}
