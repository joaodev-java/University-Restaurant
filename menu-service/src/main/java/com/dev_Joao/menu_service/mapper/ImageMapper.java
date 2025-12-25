package com.dev_Joao.menu_service.mapper;

import com.dev_Joao.menu_service.dto.ImageDTO;
import com.dev_Joao.menu_service.entity.Image;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

import java.util.List;

@Mapper(unmappedTargetPolicy = ReportingPolicy.IGNORE, componentModel = "spring")
public interface ImageMapper {
    List<ImageDTO> ImageListToImageDTOList(List<Image> images);
    ImageDTO ImageToImageDTO(Image image);
    Image ImageDTOToImage(ImageDTO imageDTO);
    List<Image> ImageListDTOToImageList(List<ImageDTO> imagesDTOs);
}
