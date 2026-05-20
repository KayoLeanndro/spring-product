package com.kl.spring_product.dto;

import java.math.BigDecimal;

public record ProductDTO(Integer id, String name, Integer quantity, BigDecimal value, String observation) {
}
