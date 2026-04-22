package com.babynotes.repository;

import com.babynotes.domain.model.WeightRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.UUID;

public interface WeightRecordRepository extends JpaRepository<WeightRecord, UUID> {
    List<WeightRecord> findByBabyIdOrderByDateAsc(UUID babyId);
}
