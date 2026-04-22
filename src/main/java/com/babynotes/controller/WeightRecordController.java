package com.babynotes.controller;

import com.babynotes.dto.WeightRecordRequest;
import com.babynotes.dto.WeightRecordResponse;
import com.babynotes.service.WeightRecordService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/weight-records")
@RequiredArgsConstructor
public class WeightRecordController {

    private final WeightRecordService service;

    @GetMapping
    public List<WeightRecordResponse> findAll(@RequestParam(required = false) UUID babyId) {
        return service.findAll(babyId);
    }

    @GetMapping("/{id}")
    public WeightRecordResponse findById(@PathVariable UUID id) {
        return service.findById(id);
    }

    @PostMapping
    public ResponseEntity<WeightRecordResponse> create(@Valid @RequestBody WeightRecordRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(request));
    }

    @PutMapping("/{id}")
    public WeightRecordResponse update(@PathVariable UUID id, @Valid @RequestBody WeightRecordRequest request) {
        return service.update(id, request);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
