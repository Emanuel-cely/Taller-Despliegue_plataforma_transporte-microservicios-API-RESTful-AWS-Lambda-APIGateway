package edu.escuelaing.transport.model;

public class Ride {
    private static long counter = 1;
    private Long id;
    private String origin;
    private String destination;
    private Long driverId;
    private Long passengerId;
    private String status;

    public Ride() {
        this.id = counter++;
        this.status = "PENDIENTE";
    }

    public Long getId() { return id; }
    public String getOrigin() { return origin; }
    public void setOrigin(String origin) { this.origin = origin; }
    public String getDestination() { return destination; }
    public void setDestination(String destination) { this.destination = destination; }
    public Long getDriverId() { return driverId; }
    public void setDriverId(Long driverId) { this.driverId = driverId; }
    public Long getPassengerId() { return passengerId; }
    public void setPassengerId(Long passengerId) { this.passengerId = passengerId; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
