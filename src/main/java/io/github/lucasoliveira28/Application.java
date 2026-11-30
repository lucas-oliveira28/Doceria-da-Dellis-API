package io.github.lucasoliveira28;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = "io.github.lucasoliveira28")
public class Application {
    public static void main(String[] args) {
        SpringApplication.run(Application.class);
    }
}
