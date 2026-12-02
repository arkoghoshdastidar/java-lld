package com.amazon.locker.system.account;

public class Customer extends User {
    public boolean cancelOrder(String orderID) {
        return true;
    }

    public boolean returnOrder(List<Item> items) {
        return true;
    }

    public boolean placeOrder(List<Item> items) {
        return true;
    }

    public boolean pickUpPackage(String packageId, String OTP) {
        return true;
    }
}