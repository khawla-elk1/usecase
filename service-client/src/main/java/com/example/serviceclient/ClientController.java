package com.example.serviceclient;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.reactive.function.client.WebClient;

@RestController
@RequestMapping("/api/clients")
public class ClientController {

    // PART 1: RestTemplate
    @Autowired
    private RestTemplate restTemplate;

    @GetMapping("/{id}/car/rest")
    public Object getCarRest(@PathVariable Long id) {
        // TEMPORARY: hardcoded URL as per Part A2 check
        // We will switch to logical name later using @LoadBalanced or manual lookup if
        // needed, but for now hardcoded allows check A2.
        // Actually, Part B says "Appeler http://SERVICE-VOITURE/... (ou localhost in
        // phase de test)"
        // Since I'm in A2, I'll use localhost:8081
        String url = "http://service-voiture/api/cars/byClient/" + id;
        return restTemplate.getForObject(url, Object.class);
    }

    // PART 2: Feign
    @Autowired
    private CarFeignClient carFeignClient;

    @GetMapping("/{id}/car/feign")
    public Object getCarFeign(@PathVariable Long id) {
        return carFeignClient.getCar(id);
    }

    // PART 3: WebClient
    @Autowired
    private WebClient.Builder webClientBuilder;

    @GetMapping("/{id}/car/webclient")
    public Object getCarWebClient(@PathVariable Long id) {
        return webClientBuilder.build()
                .get()
                .uri("http://service-voiture/api/cars/byClient/" + id)
                .retrieve()
                .bodyToMono(Object.class)
                .block(); // Blocking for sync comparison
    }

}

// Feign Interface
// NOTE: url argument is temporary for A2 test if discovery not ready, but we
// should prepare for Discovery.
// However, if we use name="service-voiture" and discovery is NOT ready, it
// fails.
// We can use url="http://localhost:8081" temporarily or just rely on Eureka
// being up (which I Set up in C1).
// The plan says "Test A2: Services in fixed URL mode". So I will put url
// hardcoded for now, or use name but ensure Eureka IS running.
// BUT, Part A2 instructions say "services encore en mode URL fixe".
// So I will use url param in FeignClient.
@FeignClient(name = "service-voiture")
interface CarFeignClient {
    @GetMapping("/api/cars/byClient/{clientId}")
    Object getCar(@PathVariable("clientId") Long clientId);
}
