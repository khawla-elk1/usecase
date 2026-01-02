package com.example.servicevoiture;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
public class ServiceVoitureApplication {

	public static void main(String[] args) {
		SpringApplication.run(ServiceVoitureApplication.class, args);
	}

}

@RestController
class CarController {

    @GetMapping("/api/cars/byClient/{clientId}")
    public Car getCar(@PathVariable Long clientId) {
        // Simulation of delay
        try {
            Thread.sleep(50); // 50ms delay
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        return new Car(10L, "Toyota", "Yaris", clientId);
    }
}

class Car {
    private Long id;
    private String marque;
    private String modele;
    private Long clientId;

    public Car(Long id, String marque, String modele, Long clientId) {
        this.id = id;
        this.marque = marque;
        this.modele = modele;
        this.clientId = clientId;
    }

    public Long getId() { return id; }
    public String getMarque() { return marque; }
    public String getModele() { return modele; }
    public Long getClientId() { return clientId; }
}
