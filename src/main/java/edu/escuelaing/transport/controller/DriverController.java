package edu.escuelaing.transport.controller;

import edu.escuelaing.transport.model.Driver;
import edu.escuelaing.transport.service.DriverService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/drivers")
@CrossOrigin(origins = "http://localhost:8080")
public class DriverController {

    private final DriverService driverService;

    // Inyección de dependencias
    public DriverController(DriverService driverService) {
        this.driverService = driverService;
    }

    // Obtener todos los conductores
    @GetMapping
    public List<Driver> getAllDrivers() {
        return driverService.getAllDrivers();
    }

    // Crear un nuevo conductor
    @PostMapping
    public Driver addDriver(@RequestBody Driver driver) {
        return driverService.addDriver(driver);
    }

    // Obtener un conductor por su ID
    @GetMapping("/{id}")
    public Driver getDriverById(@PathVariable Long id) {
        return driverService.getDriverById(id);
    }
}
