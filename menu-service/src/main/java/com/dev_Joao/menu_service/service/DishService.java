package com.dev_Joao.menu_service.service;

import com.dev_Joao.menu_service.dto.DishDTO;
import com.dev_Joao.menu_service.entity.Dish;
import com.dev_Joao.menu_service.entity.Image;
import com.dev_Joao.menu_service.mapper.DishMapper;
import com.dev_Joao.menu_service.mapper.ImageMapper;
import com.dev_Joao.menu_service.repository.DishRepository;
import com.dev_Joao.menu_service.request.DishPostRequest;
import com.dev_Joao.menu_service.request.DishPutRequest;
import lombok.RequiredArgsConstructor;
import org.apache.coyote.BadRequestException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class DishService {

    private final DishRepository dishRepository;
    private final DishMapper dishMapper;

    public List<DishDTO> findAll(){
        return dishMapper.listDishToListDishDTO(dishRepository.findAll());
    }

    public DishDTO findByIdOrElseThrowBadRequestException(Long id) throws BadRequestException {
        Optional<Dish> dishDataById = dishRepository.findById(id);
        return dishMapper.dishToDishDTO(dishDataById
                .orElseThrow(() -> new BadRequestException("Id Not Found")));
    }

    public DishDTO findByName(String name){
        return dishMapper.dishToDishDTO(dishRepository.findByName(name));
    }

    public List<DishDTO> findByCalories(Integer calories){
        return dishMapper.listDishToListDishDTO(dishRepository.findByCalories(calories));
    }

    @Transactional
    public Dish save(DishPostRequest dishPostRequest){
        Dish dishDataTransfer =  dishMapper.dishPostRequestToDish(dishPostRequest);
        return dishRepository.save(dishDataTransfer);
    }
    @Transactional
    public void replace(Long id, DishPutRequest dishPutRequest) {
        Dish dishDataTransfer =  dishMapper.dishPutRequestToDish(dishPutRequest);
        Dish dishDataById = dishRepository.getReferenceById(id);
        dishDataTransfer.setId(dishDataById.getId());
        dishRepository.save(dishDataTransfer);
    }

    public void deleteById(Long id){
        dishRepository.delete(dishRepository.getReferenceById(id));
    }

}
