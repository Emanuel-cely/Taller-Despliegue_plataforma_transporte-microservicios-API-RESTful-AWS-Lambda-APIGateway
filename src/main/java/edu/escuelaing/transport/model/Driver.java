package edu.escuelaing.transport.model;

public class Driver {
    private Long id;
    private String name;
    private String vehicle;

    public Driver() {}

    public Driver(Long id, String name, String vehicle) {
        this.id = id;
        this.name = name;
        this.vehicle = vehicle;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getVehicle() { return vehicle; }
    public void setVehicle(String vehicle) { this.vehicle = vehicle; }
}
