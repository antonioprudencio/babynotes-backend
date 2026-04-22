package com.babynotes.service;

import com.babynotes.domain.model.Baby;
import com.babynotes.dto.BabyRequest;
import com.babynotes.dto.BabyResponse;
import com.babynotes.exception.ResourceNotFoundException;
import com.babynotes.repository.BabyRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class BabyService {

    private final BabyRepository repository;

    public List<BabyResponse> findAll() {
        return repository.findAll().stream().map(BabyResponse::from).toList();
    }

    public BabyResponse findById(UUID id) {
        return repository.findById(id)
                .map(BabyResponse::from)
                .orElseThrow(() -> new ResourceNotFoundException("Baby not found: " + id));
    }

    public BabyResponse create(BabyRequest request) {
        Baby baby = Baby.builder().name(request.name()).build();
        return BabyResponse.from(repository.save(baby));
    }

    public BabyResponse update(UUID id, BabyRequest request) {
        Baby baby = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Baby not found: " + id));
        baby.setName(request.name());
        return BabyResponse.from(repository.save(baby));
    }

    public void delete(UUID id) {
        if (!repository.existsById(id)) {
            throw new ResourceNotFoundException("Baby not found: " + id);
        }
        repository.deleteById(id);
    }
}
