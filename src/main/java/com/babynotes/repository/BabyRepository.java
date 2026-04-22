package com.babynotes.repository;

import com.babynotes.domain.model.Baby;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.UUID;

public interface BabyRepository extends JpaRepository<Baby, UUID> {
}
