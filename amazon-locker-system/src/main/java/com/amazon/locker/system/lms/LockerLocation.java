package com.amazon.locker.system.lms;

import com.amazon.locker.system.models.Item;
import com.amazon.locker.system.models.Order;

import java.util.HashMap;
import java.util.List;

public class LockerLocation {
    private int ID;
    private String address;
    private List<Locker> lockers;

    public HashMap<Locker, List<Item>> findLocerAvailability(Order order) {
        return new HashMap<>();
    }
}
