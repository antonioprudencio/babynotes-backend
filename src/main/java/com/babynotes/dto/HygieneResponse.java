package com.babynotes.dto;

import com.babynotes.domain.enums.HygieneType;
import com.babynotes.domain.model.Hygiene;
import java.time.LocalDateTime;
import java.util.UUID;

public record HygieneResponse(UUID id, UUID babyId, LocalDateTime dateTime, HygieneType type, String observation) {

    public static HygieneResponse from(Hygiene hygiene) {
        return new HygieneResponse(
                hygiene.getId(),
                hygiene.getBaby().getId(),
                hygiene.getDateTime(),
                hygiene.getType(),
                hygiene.getObservation()
        );
    }
}
