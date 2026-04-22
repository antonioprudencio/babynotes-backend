package com.babynotes.service;

import com.babynotes.domain.model.Baby;
import com.babynotes.domain.model.WeightRecord;
import com.babynotes.dto.WeightRecordRequest;
import com.babynotes.dto.WeightRecordResponse;
import com.babynotes.exception.ResourceNotFoundException;
import com.babynotes.repository.BabyRepository;
import com.babynotes.repository.WeightRecordRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class WeightRecordService {

    private final WeightRecordRepository repository;
    private final BabyRepository babyRepository;

    public List<WeightRecordResponse> findAll(UUID babyId) {
        if (babyId != null) {
            return repository.findByBabyIdOrderByDateAsc(babyId).stream().map(WeightRecordResponse::from).toList();
        }
        return repository.findAll().stream().map(WeightRecordResponse::from).toList();
    }

    public WeightRecordResponse findById(UUID id) {
        return repository.findById(id)
                .map(WeightRecordResponse::from)
                .orElseThrow(() -> new ResourceNotFoundException("Weight record not found: " + id));
    }

    public WeightRecordResponse create(WeightRecordRequest request) {
        Baby baby = babyRepository.findById(request.babyId())
                .orElseThrow(() -> new ResourceNotFoundException("Baby not found: " + request.babyId()));
        WeightRecord record = WeightRecord.builder()
                .baby(baby)
                .date(request.date())
                .weightKg(request.weightKg())
                .build();
        return WeightRecordResponse.from(repository.save(record));
    }

    public WeightRecordResponse update(UUID id, WeightRecordRequest request) {
        WeightRecord record = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Weight record not found: " + id));
        Baby baby = babyRepository.findById(request.babyId())
                .orElseThrow(() -> new ResourceNotFoundException("Baby not found: " + request.babyId()));
        record.setBaby(baby);
        record.setDate(request.date());
        record.setWeightKg(request.weightKg());
        return WeightRecordResponse.from(repository.save(record));
    }

    public void delete(UUID id) {
        if (!repository.existsById(id)) {
            throw new ResourceNotFoundException("Weight record not found: " + id);
        }
        repository.deleteById(id);
    }
}
