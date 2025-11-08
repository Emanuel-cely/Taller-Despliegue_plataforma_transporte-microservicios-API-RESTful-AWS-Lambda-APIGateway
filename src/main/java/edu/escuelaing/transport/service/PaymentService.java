package edu.escuelaing.transport.service;

import edu.escuelaing.transport.model.Payment;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class PaymentService {

    private final List<Payment> payments = new ArrayList<>();

    // Obtener todos los pagos
    public List<Payment> getAllPayments() {
        return payments;
    }

    // Agregar un nuevo pago
    public Payment addPayment(Payment payment) {
        if (payment.getId() == null) {
            payment.setId((long) (payments.size() + 1)); // ID autoincremental
        }
        if (payment.getStatus() == null || payment.getStatus().isEmpty()) {
            payment.setStatus("PENDIENTE");
        }
        payments.add(payment);
        return payment;
    }

    // Buscar un pago por ID
    public Payment getPaymentById(Long id) {
        return payments.stream()
                .filter(p -> p.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    // Actualizar el estado de un pago
    public Payment updatePaymentStatus(Long id, String newStatus) {
        Payment payment = getPaymentById(id);
        if (payment != null) {
            payment.setStatus(newStatus);
        }
        return payment;
    }

    // Actualizar método de pago
    public Payment updatePaymentMethod(Long id, String newMethod) {
        Payment payment = getPaymentById(id);
        if (payment != null) {
            payment.setMethod(newMethod);
        }
        return payment;
    }

    // Eliminar pago
    public boolean deletePayment(Long id) {
        return payments.removeIf(p -> p.getId().equals(id));
    }
}
