package com.dev_Joao.menu_service.request;

import com.dev_Joao.menu_service.entity.Image;

import java.util.List;

public record DishPutRequest ( String name, String description, Integer calories){}