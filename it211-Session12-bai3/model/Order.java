package com.example.bai3.model;

import lombok.*;
import lombok.experimental.FieldDefaults;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class Order {
    Long id;
    String customerName;
    String product;
    Integer quantity;
    Double totalAmount;
}
