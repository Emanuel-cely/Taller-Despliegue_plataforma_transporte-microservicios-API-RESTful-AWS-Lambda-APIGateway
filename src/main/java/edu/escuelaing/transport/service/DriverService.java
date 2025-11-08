package edu.escuelaing.transport.service;

import edu.escuelaing.transport.model.Driver;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class DriverService {
    private final List<Driver> drivers = new ArrayList<>();

    public List<Driver> getAllDrivers() {
        return drivers;
    }

    public Driver addDriver(Driver driver) {
        if (driver.getId() == null) {
            driver.setId((long) (drivers.size() + 1)); // autoincremental
        }
        drivers.add(driver);
        return driver;
    }

    public Driver getDriverById(Long id) {
        return drivers.stream()
                .filter(d -> d.getId().equals(id))
                .findFirst()
                .orElse(null);
    }
}
