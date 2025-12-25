package com.dev_Joao.menu_service.controller;

import com.dev_Joao.menu_service.dto.DishDTO;
import com.dev_Joao.menu_service.entity.Dish;
import com.dev_Joao.menu_service.request.DishPostRequest;
import com.dev_Joao.menu_service.request.DishPutRequest;
import com.dev_Joao.menu_service.service.DishService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.apache.coyote.BadRequestException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = "api/v1/dish")
@RequiredArgsConstructor
public class DishController {
    @Autowired
    DishService dishService;

    @GetMapping
    public ResponseEntity<List<DishDTO>> findAll(){
        return new ResponseEntity<>(dishService.findAll(), HttpStatus.OK);
    }
    @GetMapping(path = "id/{id}")
    public ResponseEntity<DishDTO> findById(@PathVariable Long id) throws BadRequestException {
        return new ResponseEntity<>(dishService.findByIdOrElseThrowBadRequestException(id), HttpStatus.OK);
    }
    @GetMapping(path = "name/{name}")
    public ResponseEntity<DishDTO> findByName(@PathVariable String name)  {
        return new ResponseEntity<>(dishService.findByName(name), HttpStatus.OK);
    }
    @GetMapping(path = "calories/{calories}")
    public ResponseEntity<List<DishDTO>> findByCalories(@PathVariable Integer calories){
        return new ResponseEntity<>(dishService.findByCalories(calories), HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<Dish> save (@Validated @RequestBody DishPostRequest dishPostRequest){
        return new ResponseEntity<>(dishService.save(dishPostRequest), HttpStatus.CREATED);
    }
    @PutMapping(path = "id/{id}")
    public ResponseEntity<?> replace (@PathVariable Long id,
                                         @RequestBody @Valid DishPutRequest dishPutRequest)
                                            throws BadRequestException {
        dishService.replace(id, dishPutRequest);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
    @DeleteMapping(path = "id/{id}")
    public ResponseEntity<Void> deleteById (@PathVariable Long id) throws BadRequestException {
        dishService.deleteById(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

}
