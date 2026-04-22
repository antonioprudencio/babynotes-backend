package com.babynotes.service;

import com.babynotes.domain.model.Baby;
import com.babynotes.domain.model.Hygiene;
import com.babynotes.dto.HygieneRequest;
import com.babynotes.dto.HygieneResponse;
import com.babynotes.exception.ResourceNotFoundException;
import com.babynotes.repository.BabyRepository;
import com.babynotes.repository.HygieneRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class HygieneService {

    private final HygieneRepository repository;
    private final BabyRepository babyRepository;

    public List<HygieneResponse> findAll(UUID babyId) {
        if (babyId != null) {
            return repository.findByBabyId(babyId).stream().map(HygieneResponse::from).toList();
        }
        return repository.findAll().stream().map(HygieneResponse::from).toList();
    }

    public HygieneResponse findById(UUID id) {
        return repository.findById(id)
                .map(HygieneResponse::from)
                .orElseThrow(() -> new ResourceNotFoundException("Hygiene record not found: " + id));
    }

    public HygieneResponse create(HygieneRequest request) {
        Baby baby = babyRepository.findById(request.babyId())
                .orElseThrow(() -> new ResourceNotFoundException("Baby not found: " + request.babyId()));
        Hygiene hygiene = Hygiene.builder()
                .baby(baby)
                .dateTime(request.dateTime())
                .type(request.type())
                .observation(request.observation())
                .build();
        return HygieneResponse.from(repository.save(hygiene));
    }

    public HygieneResponse update(UUID id, HygieneRequest request) {
        Hygiene hygiene = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Hygiene record not found: " + id));
        Baby baby = babyRepository.findById(request.babyId())
                .orElseThrow(() -> new ResourceNotFoundException("Baby not found: " + request.babyId()));
        hygiene.setBaby(baby);
        hygiene.setDateTime(request.dateTime());
        hygiene.setType(request.type());
        hygiene.setObservation(request.observation());
        return HygieneResponse.from(repository.save(hygiene));
    }

    public void delete(UUID id) {
        if (!repository.existsById(id)) {
            throw new ResourceNotFoundException("Hygiene record not found: " + id);
        }
        repository.deleteById(id);
    }
}
