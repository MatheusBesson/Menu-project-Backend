package com.math.Menu.project.fullstack.DTO;


import com.math.Menu.project.fullstack.model.Dish;

public record DishResponseDTO(Long id, String title, double price, String imageUrl) {

    public DishResponseDTO(Dish dish) {
        this(dish.getId(),dish.getTitle(), dish.getPrice(), dish.getImageUrl());
    }

}
