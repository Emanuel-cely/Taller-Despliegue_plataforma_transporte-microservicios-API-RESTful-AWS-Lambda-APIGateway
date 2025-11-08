package edu.escuelaing.transport.controller;

import edu.escuelaing.transport.model.Ride;
import edu.escuelaing.transport.service.RideService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/rides")
public class RideController {

    private final RideService rideService;

    public RideController(RideService rideService) {
        this.rideService = rideService;
    }

    @GetMapping
    public List<Ride> getAllRides() {
        return rideService.getAllRides();
    }

    @PostMapping
    public Ride addRide(@RequestBody Ride ride) {
        return rideService.addRide(ride);
    }

    @GetMapping("/{id}")
    public Ride getRide(@PathVariable String id) {
        return rideService.getRideById(id);
    }
}
