package com.babynotes.domain.model;

import com.babynotes.domain.enums.HygieneType;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "hygiene_records")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Hygiene {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "baby_id", nullable = false)
    private Baby baby;

    @Column(nullable = false)
    private LocalDateTime dateTime;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private HygieneType type;

    private String observation;
}
