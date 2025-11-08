package edu.escuelaing.transport.service;

import edu.escuelaing.transport.model.Ride;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class RideService {

    private final List<Ride> rides = new ArrayList<>();

    public List<Ride> getAllRides() {
        return rides;
    }

    public Ride addRide(Ride ride) {
        rides.add(ride);
        return ride;
    }

    public Ride getRideById(String id) {
        Optional<Ride> ride = rides.stream().filter(r -> r.getId().equals(id)).findFirst();
        return ride.orElse(null);
    }
}
