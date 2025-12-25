package com.dev_Joao.menu_service.service;

import com.dev_Joao.menu_service.dto.DishImageDTO;
import com.dev_Joao.menu_service.entity.Dish;
import com.dev_Joao.menu_service.entity.DishImage;
import com.dev_Joao.menu_service.entity.Image;
import com.dev_Joao.menu_service.mapper.DishImageMapper;
import com.dev_Joao.menu_service.mapper.DishMapper;
import com.dev_Joao.menu_service.mapper.ImageMapper;
import com.dev_Joao.menu_service.repository.DishImageRepository;
import com.dev_Joao.menu_service.repository.DishRepository;
import com.dev_Joao.menu_service.repository.ImageRepository;
import com.dev_Joao.menu_service.request.DishImagePostRequest;
import com.dev_Joao.menu_service.request.DishImagePutRequest;
import lombok.RequiredArgsConstructor;
import org.apache.coyote.BadRequestException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class DishImageService {

    private final DishImageRepository dishImageRepository;
    private final DishImageMapper dishImageMapper;

    private final DishService dishService;
    private final DishRepository dishRepository;
    private final DishMapper dishMapper;

    private final ImageService imageService;
    private final ImageRepository imageRepository;
    private final ImageMapper imageMapper;

    public List<DishImageDTO> findAll(){
        return dishImageMapper.dishImageListToDishImageDTOList(dishImageRepository.findAll());
    }

    public DishImageDTO findByIdOrElseThrowBadRequestException(Long id) throws BadRequestException {
        Optional<DishImage> dishDataById = dishImageRepository.findById(id);
        return dishImageMapper.dishImageToDishImageDTO(dishDataById.
                orElseThrow(() -> new BadRequestException("Id not found!")));
    }

    public List<DishImageDTO> findByDishName(String name){
        List<DishImage> dishImagesDataByDishName = dishImageRepository.findByDish_Name(name);
        return dishImageMapper.dishImageListToDishImageDTOList(dishImagesDataByDishName);
    }

    public List<DishImageDTO> findByImageFileName(String fileName){
        List<DishImage> dishImagesDataByImageFileName = dishImageRepository.findByImage_FileName(fileName);
        return dishImageMapper.dishImageListToDishImageDTOList(dishImagesDataByImageFileName);
    }

    public DishImageDTO save(DishImagePostRequest dishImagePostRequest) throws BadRequestException {
        Dish dishData = dishRepository.getReferenceById(dishImagePostRequest.dishId());
        Image imageData = imageRepository.getReferenceById(dishImagePostRequest.imageId());
        DishImage dishImageDataTransfer = dishImageMapper.dishImagePostRequestToDishImage(dishImagePostRequest);
        dishImageDataTransfer.setDish(dishData);
        dishImageDataTransfer.setImage(imageData);
        return dishImageMapper.dishImageToDishImageDTO(dishImageRepository.save(dishImageDataTransfer));
    }

    public void replace(Long id, DishImagePutRequest dishImagePutRequest){
        DishImage dishImageDataById = dishImageRepository.getReferenceById(id);
        Dish dishDataById = dishRepository.getReferenceById(dishImagePutRequest.dishId());
        Image imageDataById = imageRepository.getReferenceById(dishImagePutRequest.imageId());

        dishImageDataById.setId(id);
        dishImageDataById.setDish(dishDataById);
        dishImageDataById.setImage(imageDataById);

        dishImageRepository.save(dishImageDataById);
    }

    public void delete(Long id){
        DishImage dishImageDataById = dishImageRepository.getReferenceById(id);
        dishImageRepository.delete(dishImageDataById);
    }
}
