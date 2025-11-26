package com.aldisued.iot.monitoring.repository;

import com.aldisued.iot.monitoring.entity.SensorReading;
import com.aldisued.iot.monitoring.entity.SensorType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface SensorReadingRepository extends JpaRepository<SensorReading, String> {

    @Query("""
            select avg(sr.value) \
            from SensorReading sr \
             inner join sr.sensor s \
            where sr.timestamp > :from and sr.timestamp < :to and s.type = 'TEMPERATURE'""")
    Optional<Double> getAverageTemperature(LocalDateTime from, LocalDateTime to);

    @Query("""
            select sr.value \
            from SensorReading sr \
            inner join sr.sensor s \
            where sr.timestamp > :from and sr.timestamp < :to and s.type = :sensorType \
            order by sr.timestamp""")
    List<Double> findMeasurementValuesBySensorType(SensorType sensorType, LocalDateTime from, LocalDateTime to);
}
