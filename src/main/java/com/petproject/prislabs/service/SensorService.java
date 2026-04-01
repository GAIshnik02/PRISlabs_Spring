package com.petproject.prislabs.service;

import com.petproject.prislabs.domain.SensorData;
import com.petproject.prislabs.event.EventBus;
import com.petproject.prislabs.event.SensorDataEvent;
import com.petproject.prislabs.repository.SensorDataRepository;
import org.springframework.stereotype.Service;

@Service
public class SensorService {

    private final SensorDataRepository repository;
    private final EventBus eventBus;

    public SensorService(SensorDataRepository repository, EventBus eventBus) {
        this.repository = repository;
        this.eventBus = eventBus;
    }

    public SensorData save(SensorData data) {
        SensorData saved = repository.save(data);

        eventBus.publish(new SensorDataEvent(saved));

        return saved;
    }
}