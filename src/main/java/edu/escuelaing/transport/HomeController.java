package edu.escuelaing.transport;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

    @GetMapping("")
    public String home() {
        return "🚗 Bienvenido a TransportApp API — Spring Boot funcionando correctamente!";
    }
}
