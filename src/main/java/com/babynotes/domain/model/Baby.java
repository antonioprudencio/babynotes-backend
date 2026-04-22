package com.babynotes.domain.model;

import jakarta.persistence.*;
import lombok.*;
import java.util.UUID;

@Entity
@Table(name = "babies")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Baby {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false)
    private String name;
}
