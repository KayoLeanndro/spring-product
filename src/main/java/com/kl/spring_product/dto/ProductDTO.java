package com.kl.spring_product.dto;

import java.math.BigDecimal;

public record ProductDTO(
        String name,
        Integer quantity,
        BigDecimal value,
        String observation) {
}
