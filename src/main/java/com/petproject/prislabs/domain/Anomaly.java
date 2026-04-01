package com.petproject.prislabs.domain;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class Anomaly {

    @Id
    @GeneratedValue
    private Long id;

    private String type;
    private double value;
    private String severity;

    private LocalDateTime timestamp = LocalDateTime.now();

    // getters/setters
}
