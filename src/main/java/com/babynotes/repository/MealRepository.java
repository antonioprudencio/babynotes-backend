package com.babynotes.repository;

import com.babynotes.domain.model.Meal;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.UUID;

public interface MealRepository extends JpaRepository<Meal, UUID> {
    List<Meal> findByBabyId(UUID babyId);
}
