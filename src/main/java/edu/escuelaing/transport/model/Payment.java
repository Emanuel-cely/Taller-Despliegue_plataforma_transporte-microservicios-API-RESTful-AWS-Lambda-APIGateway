package edu.escuelaing.transport.model;

public class Payment {

    private Long id;           // ID autogenerado
    private String method;     // Método de pago (Tarjeta, Efectivo, etc.)
    private Double amount;     // Monto del pago
    private String status;     // Estado del pago (PENDIENTE, PAGADO, FALLIDO)
    private Long rideId;       // ID del viaje asociado (opcional)

    // Constructor vacío (requerido por Spring)
    public Payment() {}

    // Constructor completo
    public Payment(Long id, String method, Double amount, String status, Long rideId) {
        this.id = id;
        this.method = method;
        this.amount = amount;
        this.status = status;
        this.rideId = rideId;
    }

    // Getters y Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getMethod() {
        return method;
    }

    public void setMethod(String method) {
        this.method = method;
    }

    public Double getAmount() {
        return amount;
    }

    public void setAmount(Double amount) {
        this.amount = amount;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Long getRideId() {
        return rideId;
    }

    public void setRideId(Long rideId) {
        this.rideId = rideId;
    }
}
