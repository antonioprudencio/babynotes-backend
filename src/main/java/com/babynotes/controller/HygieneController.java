package com.babynotes.controller;

import com.babynotes.dto.HygieneRequest;
import com.babynotes.dto.HygieneResponse;
import com.babynotes.service.HygieneService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/hygiene")
@RequiredArgsConstructor
public class HygieneController {

    private final HygieneService service;

    @GetMapping
    public List<HygieneResponse> findAll(@RequestParam(required = false) UUID babyId) {
        return service.findAll(babyId);
    }

    @GetMapping("/{id}")
    public HygieneResponse findById(@PathVariable UUID id) {
        return service.findById(id);
    }

    @PostMapping
    public ResponseEntity<HygieneResponse> create(@Valid @RequestBody HygieneRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(request));
    }

    @PutMapping("/{id}")
    public HygieneResponse update(@PathVariable UUID id, @Valid @RequestBody HygieneRequest request) {
        return service.update(id, request);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
