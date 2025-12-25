package com.dev_Joao.menu_service.controller;

import com.dev_Joao.menu_service.dto.ImageDTO;
import com.dev_Joao.menu_service.service.ImageService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.apache.coyote.BadRequestException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping(path = "api/v1/image")
@RequiredArgsConstructor
public class ImageController {
    private final ImageService imageService;

    @GetMapping
    public ResponseEntity<List<ImageDTO>> findAll(){
        return new ResponseEntity<>(imageService.findAll(), HttpStatus.OK);
    }
    @GetMapping(path = "id/{id}")
    public ResponseEntity<ImageDTO> findById(@PathVariable  Long id) throws BadRequestException {
        return new ResponseEntity<>(imageService.findByIdOrElseThrowBadRequestException(id), HttpStatus.OK);
    }
    @GetMapping(path = "/url")
    public ResponseEntity<ImageDTO> findByUrl(@RequestBody String url){
        return new ResponseEntity<>(imageService.findByUrl(url), HttpStatus.OK);
    }
    @GetMapping(path = "fileName/{fileName}")
    public ResponseEntity<ImageDTO> findByFileName(@PathVariable  String fileName){
        return new ResponseEntity<>(imageService.findByFileName(fileName), HttpStatus.OK);
    }
    @GetMapping(path = "date/{date}")
    public ResponseEntity<ImageDTO> findById(@PathVariable LocalDateTime date){
        return new ResponseEntity<>(imageService.findByDate(date), HttpStatus.OK);
    }
    @PostMapping(path = "/image", consumes = "multipart/form-data")
    public ResponseEntity<?> uploadImage (@Valid @RequestParam("file") MultipartFile file){
        if(file.isEmpty()){
            return new ResponseEntity<>("File not found", HttpStatus.BAD_REQUEST);
        }
        try {
            return new ResponseEntity<>(imageService.save(file), HttpStatus.CREATED);
        } catch (IOException e) {
            return new ResponseEntity<>("Error processing upload", HttpStatus.BAD_REQUEST);
        }
    }
}
