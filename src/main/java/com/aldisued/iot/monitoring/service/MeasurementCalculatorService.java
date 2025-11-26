package com.aldisued.iot.monitoring.service;


import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class MeasurementCalculatorService {

    public List<Double> filterByAverageDeviation(List<Double> values, Double deviation) {
        if (deviation == null || deviation < 0 || deviation > 1) {
            throw new IllegalArgumentException();
        }
        if (values.isEmpty()) {
            return values;
        }

        double avg = values.stream().mapToDouble(value -> value).average().getAsDouble();
        double devValue = avg * deviation;
        double minRange = avg - devValue;
        double maxRange = avg + devValue;

        return values.stream()
                .filter(v -> v >= minRange && v <= maxRange)
                .toList();
    }

    public List<Double> getMovingAverage(List<Double> data, int windowSize) {
        if (windowSize <= 0 || windowSize > data.size()) {
            throw new IllegalArgumentException();
        }
        List<Double> ret = new ArrayList<>();
        for (int i = 0; i <= (data.size() - windowSize); i++) {
            ret.add(data.subList(i, i + windowSize)
                    .stream().mapToDouble(value -> value).average().getAsDouble());
        }

        return ret;
    }

}
