package com.amazon.locker.system.models;

import com.amazon.locker.system.enums.OrderStatus;
import com.amazon.locker.system.enums.PaymentStatus;

import java.util.List;

public class Order {
    private int id;
    private List<Item> items;
    private double totalPrice;
    private OrderStatus orderStatus;
    private PaymentStatus paymentStatus;

    Order(int id) {
        this.id = id;
    }
}