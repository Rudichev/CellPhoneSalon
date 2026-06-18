package com.CellPhoneSalon;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class CellPhoneSalonApplication {
    public static void main(String[] args) {
        SpringApplication.run(CellPhoneSalonApplication.class, args);
        System.out.println("http://localhost:8080");
    }
}
