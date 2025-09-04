package com.math.Menu.project.fullstack.repository;

import com.math.Menu.project.fullstack.model.Dish;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DishRepository extends JpaRepository<Dish, Long> {
}
