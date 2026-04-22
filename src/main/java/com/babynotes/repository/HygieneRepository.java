package com.babynotes.repository;

import com.babynotes.domain.model.Hygiene;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.UUID;

public interface HygieneRepository extends JpaRepository<Hygiene, UUID> {
    List<Hygiene> findByBabyId(UUID babyId);
}
