package com.legalsystem.core.ia;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class IaVerticalApplication {
    public static void main(String[] args) {
        SpringApplication.run(IaVerticalApplication.class, args);
        System.out.println("Módulo IA Vertical M1 ativo na porta 8082!");
    }
}