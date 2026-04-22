package com.babynotes.controller;

import com.babynotes.dto.BabyRequest;
import com.babynotes.dto.BabyResponse;
import com.babynotes.service.BabyService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/babies")
@RequiredArgsConstructor
public class BabyController {

    private final BabyService service;

    @GetMapping
    public List<BabyResponse> findAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public BabyResponse findById(@PathVariable UUID id) {
        return service.findById(id);
    }

    @PostMapping
    public ResponseEntity<BabyResponse> create(@Valid @RequestBody BabyRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(request));
    }

    @PutMapping("/{id}")
    public BabyResponse update(@PathVariable UUID id, @Valid @RequestBody BabyRequest request) {
        return service.update(id, request);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
