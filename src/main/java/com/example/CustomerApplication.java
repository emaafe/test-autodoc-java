package com.example;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
/** Punto de entrada del sistema de clientes. */
@SpringBootApplication
public class CustomerApplication {
    /**
     * Inicia la aplicación Spring Boot.
     * @param args argumentos de inicio de la aplicación
     */
    public static void main(String[] args) {
        SpringApplication.run(CustomerApplication.class, args);
    }
}
