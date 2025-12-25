package com.dev_Joao.menu_service.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "dish_image")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class DishImage {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne
    @JoinColumn(columnDefinition = "dish_id", referencedColumnName = "id")
    private Dish dish;
    @ManyToOne
    @JoinColumn(columnDefinition = "image_id", referencedColumnName = "id")
    private Image image;
}
