package com.petproject.prislabs.repository;

import com.petproject.prislabs.domain.Anomaly;
import com.petproject.prislabs.domain.SensorData;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;

public interface AnomalyRepository extends JpaRepository<Anomaly, Long> {
}
