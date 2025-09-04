package com.math.Menu.project.fullstack.model;

import com.math.Menu.project.fullstack.DTO.DishRequestDTO;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Table(name = "dishes")
@Entity(name = "dishes")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(of = "id")
public class Dish {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // UUID better protection logic
    private Long id;

    @Column(unique = true, nullable = false)
    private String title;

    private String imageUrl;

    @Column(unique = true, nullable = false)
    private double price;

    public Dish(DishRequestDTO userPostData) {
        this.imageUrl = userPostData.imageUrl();
        this.title = userPostData.title();
        this.price = userPostData.price();
    }

}
