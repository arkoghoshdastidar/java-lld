package com.amazon.locker.system.account;

public class LogisticManager extends User {
    public boolean receiveReturnOrder(List<Item> items, String userID) {
        return true;
    }

    public boolean cleanUpUnpickedPackages() {
        return true;
    }
}
