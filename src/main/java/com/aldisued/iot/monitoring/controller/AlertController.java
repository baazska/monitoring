package com.aldisued.iot.monitoring.controller;

import com.aldisued.iot.monitoring.dto.AlertDto;
import com.aldisued.iot.monitoring.service.AlertService;
import jakarta.validation.constraints.NotNull;
import org.springframework.data.repository.query.Param;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/alerts")
public class AlertController {

  private final AlertService alertService;

  public AlertController(AlertService alertService) {
    this.alertService = alertService;
  }

  @GetMapping("/latest")
  public ResponseEntity<AlertDto> getLatest(@Param("sensorId") @NotNull UUID sensorId) {
      AlertDto alert = alertService.findLastAlertBySensorId(sensorId);
      if (alert != null) {
          return ResponseEntity.of(Optional.of(alert));
      } else {
          return ResponseEntity.notFound().build();
      }
  }
}
