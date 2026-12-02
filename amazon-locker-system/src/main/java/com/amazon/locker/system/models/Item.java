package com.amazon.locker.system.models;

import com.amazon.locker.system.enums.ItemStatus;
import com.amazon.locker.system.enums.Size;

import java.util.Date;

public class Item {
    private int id;
    private double price;
    private Date expirationDate;
    private Size size;
    private ItemStatus status;
    private String name;
    private String companyName;

    private Item(int id, double price, Date expirationDate, Size size, ItemStatus status, String name, String companyName) {
        this.id = id;
        this.price = price;
        this.expirationDate = expirationDate;
        this.size = size;
        this.status = status;
        this.name = name;
        this.companyName = companyName;
    }

    public static class Builder {
        private int id;
        private double price;
        private Date expirationDate;
        private Size size;
        private ItemStatus status;
        private String name;
        private String companyName;

        Builder(int id, double price) {
            this.id = id;
            this.price = price;
        }

        Builder setExpirationDate(Date expirationDate) {
            this.expirationDate = expirationDate;
            return this;
        }

        Builder setSize(Size size) {
            this.size = size;
            return this;
        }

        Builder setItemStatus(ItemStatus status) {
            this.status = status;
            return this;
        }

        Builder setName(String name) {
            this.name = name;
            return this;
        }

        Builder setCompanyName(String companyName) {
            this.companyName = companyName;
            return this;
        }

        Item build() {
            return new Item(id, price, expirationDate, size, status, name, companyName);
        }
    }
}
