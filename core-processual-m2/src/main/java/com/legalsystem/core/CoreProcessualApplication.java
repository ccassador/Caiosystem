package com.legalsystem.core;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class CoreProcessualApplication {
    public static void main(String[] args) {
        SpringApplication.run(CoreProcessualApplication.class, args);
        System.out.println("Módulo Core Processual ativo e pronto para capturas DataJud!");
    }
}