package com.babynotes.service;

import com.babynotes.domain.model.Baby;
import com.babynotes.domain.model.Medication;
import com.babynotes.dto.MedicationRequest;
import com.babynotes.dto.MedicationResponse;
import com.babynotes.exception.ResourceNotFoundException;
import com.babynotes.repository.BabyRepository;
import com.babynotes.repository.MedicationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class MedicationService {

    private final MedicationRepository repository;
    private final BabyRepository babyRepository;

    public List<MedicationResponse> findAll(UUID babyId) {
        if (babyId != null) {
            return repository.findByBabyId(babyId).stream().map(MedicationResponse::from).toList();
        }
        return repository.findAll().stream().map(MedicationResponse::from).toList();
    }

    public MedicationResponse findById(UUID id) {
        return repository.findById(id)
                .map(MedicationResponse::from)
                .orElseThrow(() -> new ResourceNotFoundException("Medication not found: " + id));
    }

    public MedicationResponse create(MedicationRequest request) {
        Baby baby = babyRepository.findById(request.babyId())
                .orElseThrow(() -> new ResourceNotFoundException("Baby not found: " + request.babyId()));
        Medication medication = Medication.builder()
                .baby(baby)
                .dateTime(request.dateTime())
                .name(request.name())
                .dose(request.dose())
                .unit(request.unit())
                .build();
        return MedicationResponse.from(repository.save(medication));
    }

    public MedicationResponse update(UUID id, MedicationRequest request) {
        Medication medication = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Medication not found: " + id));
        Baby baby = babyRepository.findById(request.babyId())
                .orElseThrow(() -> new ResourceNotFoundException("Baby not found: " + request.babyId()));
        medication.setBaby(baby);
        medication.setDateTime(request.dateTime());
        medication.setName(request.name());
        medication.setDose(request.dose());
        medication.setUnit(request.unit());
        return MedicationResponse.from(repository.save(medication));
    }

    public void delete(UUID id) {
        if (!repository.existsById(id)) {
            throw new ResourceNotFoundException("Medication not found: " + id);
        }
        repository.deleteById(id);
    }
}
