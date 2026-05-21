package com.kl.spring_product.dto;

import java.math.BigDecimal;

public class ProductDTO {

    private Integer id;
    private String name;
    private Integer quantity;
    private BigDecimal value;
    private String observation;

    // Empty Constructor (To ModelMapper Work)
    public ProductDTO() {
    }

    // Full Constructor
    public ProductDTO(Integer id, String name, Integer quantity, BigDecimal value, String observation) {
        this.id = id;
        this.name = name;
        this.quantity = quantity;
        this.value = value;
        this.observation = observation;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public BigDecimal getValue() {
        return value;
    }

    public void setValue(BigDecimal value) {
        this.value = value;
    }

    public String getObservation() {
        return observation;
    }

    public void setObservation(String observation) {
        this.observation = observation;
    }
}