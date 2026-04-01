package com.petproject.prislabs.controller;

import com.petproject.prislabs.domain.Anomaly;
import com.petproject.prislabs.repository.AnomalyRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/alerts")
public class AlertController {

    private final AnomalyRepository anomalyRepository;

    public AlertController(AnomalyRepository anomalyRepository) {
        this.anomalyRepository = anomalyRepository;
    }

    @GetMapping
    public List<Anomaly> getAll() {
        return anomalyRepository.findAll();
    }
}
