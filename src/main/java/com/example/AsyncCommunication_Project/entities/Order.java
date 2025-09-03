package com.example.AsyncCommunication_Project.entities;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Order {
    private int productId;
    private String name;
    private String productType;
    private int qty;
    private double price;
    private String trackingId;
}
