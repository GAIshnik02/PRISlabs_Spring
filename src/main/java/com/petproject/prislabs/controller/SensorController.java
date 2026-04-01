package com.petproject.prislabs.controller;

import com.petproject.prislabs.domain.SensorData;
import com.petproject.prislabs.service.SensorService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/sensor-data")
public class SensorController {

    private final SensorService sensorService;

    public SensorController(SensorService sensorService) {
        this.sensorService = sensorService;
    }

    @PostMapping
    public ResponseEntity<SensorData> create(@RequestBody SensorData data) {
        return ResponseEntity.ok(sensorService.save(data));
    }
}