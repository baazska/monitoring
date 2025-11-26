package com.aldisued.iot.monitoring.service;

import com.aldisued.iot.monitoring.exception.SensorNameExistException;
import com.aldisued.iot.monitoring.exception.SensorNameMissingException;
import com.aldisued.iot.monitoring.dto.SensorDto;
import com.aldisued.iot.monitoring.entity.Sensor;
import com.aldisued.iot.monitoring.repository.SensorRepository;
import org.springframework.stereotype.Service;

@Service
public class SensorService {

  private final SensorRepository sensorRepository;

  public SensorService(SensorRepository sensorRepository) {
    this.sensorRepository = sensorRepository;
  }

  public Sensor saveSensor(SensorDto sensor) {
    if (sensor.name() == null) {
        throw new SensorNameMissingException("Sensor name is missing");
    }
    if (sensorRepository.existsByName(sensor.name()))     {
        throw new SensorNameExistException("Sensor name is already exist");
    }

    return sensorRepository.save(new Sensor(
        sensor.name(),
        sensor.type()
    ));
  }
}
