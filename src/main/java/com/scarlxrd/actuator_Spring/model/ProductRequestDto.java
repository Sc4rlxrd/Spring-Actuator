package com.scarlxrd.actuator_Spring.model;

import java.math.BigDecimal;

public record ProductRequestDto(String name, BigDecimal price) {
}
