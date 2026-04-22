package com.babynotes.service;

import com.babynotes.domain.model.Baby;
import com.babynotes.domain.model.Meal;
import com.babynotes.dto.MealRequest;
import com.babynotes.dto.MealResponse;
import com.babynotes.exception.ResourceNotFoundException;
import com.babynotes.repository.BabyRepository;
import com.babynotes.repository.MealRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class MealService {

    private final MealRepository repository;
    private final BabyRepository babyRepository;

    public List<MealResponse> findAll(UUID babyId) {
        if (babyId != null) {
            return repository.findByBabyId(babyId).stream().map(MealResponse::from).toList();
        }
        return repository.findAll().stream().map(MealResponse::from).toList();
    }

    public MealResponse findById(UUID id) {
        return repository.findById(id)
                .map(MealResponse::from)
                .orElseThrow(() -> new ResourceNotFoundException("Meal not found: " + id));
    }

    public MealResponse create(MealRequest request) {
        Baby baby = babyRepository.findById(request.babyId())
                .orElseThrow(() -> new ResourceNotFoundException("Baby not found: " + request.babyId()));
        Meal meal = Meal.builder()
                .baby(baby)
                .dateTime(request.dateTime())
                .type(request.type())
                .volume(request.volume())
                .build();
        return MealResponse.from(repository.save(meal));
    }

    public MealResponse update(UUID id, MealRequest request) {
        Meal meal = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Meal not found: " + id));
        Baby baby = babyRepository.findById(request.babyId())
                .orElseThrow(() -> new ResourceNotFoundException("Baby not found: " + request.babyId()));
        meal.setBaby(baby);
        meal.setDateTime(request.dateTime());
        meal.setType(request.type());
        meal.setVolume(request.volume());
        return MealResponse.from(repository.save(meal));
    }

    public void delete(UUID id) {
        if (!repository.existsById(id)) {
            throw new ResourceNotFoundException("Meal not found: " + id);
        }
        repository.deleteById(id);
    }
}
