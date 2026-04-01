package com.petproject.prislabs.service;

import com.petproject.prislabs.domain.Anomaly;
import com.petproject.prislabs.domain.SensorData;
import com.petproject.prislabs.event.EventBus;
import com.petproject.prislabs.event.SensorDataEvent;
import com.petproject.prislabs.repository.AnomalyRepository;
import org.springframework.stereotype.Service;

@Service
public class AnomalyDetectionService {

    private final AnomalyRepository anomalyRepository;

    public AnomalyDetectionService(EventBus eventBus, AnomalyRepository anomalyRepository) {
        this.anomalyRepository = anomalyRepository;

        eventBus.subscribe(this::handle);
    }

    private void handle(SensorDataEvent event) {
        SensorData data = event.getData();

        if (isAnomaly(data)) {
            Anomaly anomaly = new Anomaly();
            anomaly.setType(data.getType());
            anomaly.setValue(data.getValue());
            anomaly.setSeverity("HIGH");

            anomalyRepository.save(anomaly);

            System.out.println("⚠️ Anomaly detected: " + data.getValue());
        }
    }

    private boolean isAnomaly(SensorData data) {
        // простая логика (можешь заменить на ML)
        if ("CO2".equalsIgnoreCase(data.getType())) {
            return data.getValue() > 1000;
        }
        return false;
    }
}