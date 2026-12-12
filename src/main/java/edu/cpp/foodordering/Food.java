package edu.cpp.foodordering;

import java.math.BigDecimal;

interface Food {
    String name();
    BigDecimal price();
}

record BasicFood(String name, BigDecimal price) implements Food {}
