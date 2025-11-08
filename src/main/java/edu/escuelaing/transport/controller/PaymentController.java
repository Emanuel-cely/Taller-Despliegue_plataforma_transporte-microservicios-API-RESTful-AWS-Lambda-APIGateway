package edu.escuelaing.transport.controller;

import edu.escuelaing.transport.model.Payment;
import edu.escuelaing.transport.service.PaymentService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/payments")
public class PaymentController {

    private final PaymentService paymentService;

    public PaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    @GetMapping
    public List<Payment> getAllPayments() {
        return paymentService.getAllPayments();
    }

    @PostMapping
    public Payment addPayment(@RequestBody Payment payment) {
        return paymentService.addPayment(payment);
    }

    @GetMapping("/{id}")
    public Payment getPaymentById(@PathVariable Long id) {
        return paymentService.getPaymentById(id);
    }

    @PutMapping("/{id}/status")
    public Payment updatePaymentStatus(@PathVariable Long id, @RequestParam String status) {
        return paymentService.updatePaymentStatus(id, status);
    }

    @PutMapping("/{id}/method")
    public Payment updatePaymentMethod(@PathVariable Long id, @RequestParam String method) {
        return paymentService.updatePaymentMethod(id, method);
    }

    @DeleteMapping("/{id}")
    public String deletePayment(@PathVariable Long id) {
        boolean removed = paymentService.deletePayment(id);
        return removed ? "Pago eliminado correctamente" : "Pago no encontrado";
    }
}
