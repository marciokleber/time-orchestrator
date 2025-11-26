package com.github.marciokleber.timeorchestator;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@EnableJpaAuditing
@SpringBootApplication
public class TimeOrchestatorApplication {

    public static void main(String[] args) {
        SpringApplication.run(TimeOrchestatorApplication.class, args);
    }

}
