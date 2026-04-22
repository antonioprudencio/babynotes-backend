package com.babynotes.controller;

import com.babynotes.dto.MealRequest;
import com.babynotes.dto.MealResponse;
import com.babynotes.service.MealService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/meals")
@RequiredArgsConstructor
public class MealController {

    private final MealService service;

    @GetMapping
    public List<MealResponse> findAll(@RequestParam(required = false) UUID babyId) {
        return service.findAll(babyId);
    }

    @GetMapping("/{id}")
    public MealResponse findById(@PathVariable UUID id) {
        return service.findById(id);
    }

    @PostMapping
    public ResponseEntity<MealResponse> create(@Valid @RequestBody MealRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(request));
    }

    @PutMapping("/{id}")
    public MealResponse update(@PathVariable UUID id, @Valid @RequestBody MealRequest request) {
        return service.update(id, request);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
