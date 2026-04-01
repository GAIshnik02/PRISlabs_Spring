package com.petproject.prislabs.event;

import com.petproject.prislabs.domain.SensorData;

public class SensorDataEvent {
    private final SensorData data;

    public SensorDataEvent(SensorData data) {
        this.data = data;
    }

    public SensorData getData() {
        return data;
    }
}