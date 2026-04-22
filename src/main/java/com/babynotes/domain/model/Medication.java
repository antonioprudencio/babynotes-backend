package com.babynotes.domain.model;

import com.babynotes.domain.enums.DoseUnit;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "medications")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Medication {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "baby_id", nullable = false)
    private Baby baby;

    @Column(nullable = false)
    private LocalDateTime dateTime;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private Double dose;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private DoseUnit unit;
}
