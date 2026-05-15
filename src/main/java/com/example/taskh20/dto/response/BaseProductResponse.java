package com.example.taskh20.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

@Data
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public abstract class BaseProductResponse {
    private Long id;
    private String serialNumber;
    private String manufacturer;
    private Double price;
    private Integer quantity;
    private String productType;
}