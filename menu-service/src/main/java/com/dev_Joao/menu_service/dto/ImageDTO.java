package com.dev_Joao.menu_service.dto;

import com.fasterxml.jackson.annotation.JsonFormat;

import java.time.LocalDateTime;

public record ImageDTO (String url, String fileName, @JsonFormat(pattern = "dd/MM/yyyy HH:mm:ss") LocalDateTime creationDate){
}
