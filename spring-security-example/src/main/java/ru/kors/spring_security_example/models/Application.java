package ru.kors.spring_security_example.models;


import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class Application {
    private int id;
    private String brand;
    private String model;
    private String price;
}
