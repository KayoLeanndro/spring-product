package com.kl.spring_product.view.model;

import java.math.BigDecimal;

public record ProductRequest (String name, Integer quantity, BigDecimal value, String observation) {
}
