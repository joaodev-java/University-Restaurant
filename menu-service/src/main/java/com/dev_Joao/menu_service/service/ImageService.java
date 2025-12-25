package com.dev_Joao.menu_service.service;

import com.dev_Joao.menu_service.dto.ImageDTO;
import com.dev_Joao.menu_service.entity.Image;
import com.dev_Joao.menu_service.mapper.ImageMapper;
import com.dev_Joao.menu_service.repository.ImageRepository;
import lombok.RequiredArgsConstructor;
import org.apache.coyote.BadRequestException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ImageService {
    private final ImageRepository imageRepository;
    private final ImageMapper imageMapper;
    private final LocalStorageService localStorageService;

    public List<ImageDTO> findAll(){
        return imageMapper.ImageListToImageDTOList(imageRepository.findAll());
    }
    public ImageDTO findByIdOrElseThrowBadRequestException(Long id) throws BadRequestException {
        Optional<Image> imageDataById = imageRepository.findById(id);
        return imageMapper.ImageToImageDTO(imageDataById.
                orElseThrow(() -> new BadRequestException("Id not found!")));
    }
    public ImageDTO findByUrl(String url){
        return imageMapper.ImageToImageDTO(imageRepository.findByUrl(url));
    }

    public ImageDTO findByFileName(String fileName){
        return imageMapper.ImageToImageDTO(imageRepository.findByFileName(fileName));
    }
    public ImageDTO findByDate(LocalDateTime date){
        return imageMapper.ImageToImageDTO(imageRepository.findByCreationDate(date));
    }

    @Transactional
    public Image save(MultipartFile file) throws IOException {
        String urlGenerated = localStorageService.uploadFile(file);

        Image newImage = new Image();
        newImage.setUrl(urlGenerated);
        newImage.setFileName(file.getOriginalFilename());
        newImage.setCreationDate(LocalDateTime.now());

        return imageRepository.save(newImage);
    }

}
