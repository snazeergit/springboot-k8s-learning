package com.booking.springbootk8slearning;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController()
@RequestMapping("/msg")
public class SpringbootK8sLearningApplication {

    public static void main(String[] args) {
        SpringApplication.run(SpringbootK8sLearningApplication.class, args);
    }

    @GetMapping()
    public String welcomeMessage() {
        return "🟢 Welcome to Kubernetes Spring Boot K8s Learning Application!\")";
    }

}
