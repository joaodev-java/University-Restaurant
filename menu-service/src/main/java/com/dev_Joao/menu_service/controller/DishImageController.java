package com.dev_Joao.menu_service.controller;

import com.dev_Joao.menu_service.dto.DishImageDTO;
import com.dev_Joao.menu_service.entity.DishImage;
import com.dev_Joao.menu_service.request.DishImagePostRequest;
import com.dev_Joao.menu_service.request.DishImagePutRequest;
import com.dev_Joao.menu_service.service.DishImageService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.apache.coyote.BadRequestException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = "api/v1/dishImage")
@RequiredArgsConstructor
public class DishImageController {
    private final DishImageService dishImageService;

    @GetMapping
    public ResponseEntity<List<DishImageDTO>> findAll(){
        return new ResponseEntity<>(dishImageService.findAll(), HttpStatus.OK);
    }
    @GetMapping(path = "id/{id}")
    public ResponseEntity<DishImageDTO> findById(@PathVariable Long id) throws BadRequestException {
        return new ResponseEntity<>(dishImageService.findByIdOrElseThrowBadRequestException(id), HttpStatus.OK);
    }
    @GetMapping(path = "dishName/{dishName}")
    public ResponseEntity<List<DishImageDTO>> findByDishName(@PathVariable String dishName){
        return new ResponseEntity<>(dishImageService.findByDishName(dishName), HttpStatus.OK);
    }
    @GetMapping(path = "imageFileName/{imageFileName}")
    public ResponseEntity<List<DishImageDTO>> findByImageFileName(@PathVariable String imageFileName){
        return new ResponseEntity<>(dishImageService.findByImageFileName(imageFileName), HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<DishImageDTO> save(@RequestBody DishImagePostRequest dishImagePostRequest) throws BadRequestException {
        System.out.println("REQ = " + dishImagePostRequest);
        return new ResponseEntity<>(dishImageService.save(dishImagePostRequest), HttpStatus.CREATED);
    }

    @PutMapping(path = "id/{id}")
    public ResponseEntity<Void> replace(@PathVariable Long id, @RequestBody DishImagePutRequest dishImagePutRequest){
        dishImageService.replace(id, dishImagePutRequest);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
    @DeleteMapping(path = "id/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id){
        dishImageService.delete(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

}
