package com.petproject.prislabs.event;

import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

@Component
public class EventBus {

    private final List<Consumer<SensorDataEvent>> listeners = new ArrayList<>();

    public void publish(SensorDataEvent event) {
        listeners.forEach(l -> l.accept(event));
    }

    public void subscribe(Consumer<SensorDataEvent> listener) {
        listeners.add(listener);
    }
}