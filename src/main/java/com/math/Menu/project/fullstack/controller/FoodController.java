package com.math.Menu.project.fullstack.controller;

import com.math.Menu.project.fullstack.DTO.DishRequestDTO;
import com.math.Menu.project.fullstack.DTO.DishResponseDTO;
import com.math.Menu.project.fullstack.model.Dish;
import com.math.Menu.project.fullstack.repository.DishRepository;
import jakarta.persistence.Column;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("menu") //endpoint
public class FoodController {

    @Autowired
    private DishRepository dishRepository;

    @CrossOrigin(origins = "*", allowedHeaders = "*")
    @GetMapping
    public List<DishResponseDTO> findAll() {
        List<DishResponseDTO> dishList = dishRepository.findAll().stream().map(DishResponseDTO::new).toList();
        return dishList;
    }

    @CrossOrigin(origins = "*", allowedHeaders = "*")
    @PostMapping
    public void saveDish(@RequestBody DishRequestDTO userPostData) {
        Dish dish = new Dish(userPostData);
        dishRepository.save(dish);
    }

    @CrossOrigin(origins = "*", allowedHeaders = "*")
    @DeleteMapping("/delete/{id}")
    public void deleteDish(@PathVariable Long id) {
        Dish dishForDelete = dishRepository.findById(id)
                .orElseThrow(() -> new NullPointerException("This dish doesn't exist."));

        dishRepository.delete(dishForDelete);
    }

    @CrossOrigin(origins = "*", allowedHeaders = "*")
    @PutMapping("/update/{id}")
    public Dish updateDish(@RequestBody DishRequestDTO updatedDish, @PathVariable Long id) {
        // looking in DB
        Dish existingDish = dishRepository.findById(id).orElseThrow(() -> new NullPointerException("This dish doesn't exist."));

        existingDish.setTitle(updatedDish.title());
        existingDish.setPrice(updatedDish.price());
        existingDish.setImageUrl(updatedDish.imageUrl());

        return dishRepository.save(existingDish);
    }


}
