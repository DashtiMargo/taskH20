package com.example.taskh20.dto.request;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

@Data
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public abstract class BaseProductRequest {
    private String serialNumber;
    private String manufacturer;
    private Double price;
    private Integer quantity;
}