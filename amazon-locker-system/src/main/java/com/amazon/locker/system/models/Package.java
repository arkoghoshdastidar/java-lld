package com.amazon.locker.system.models;

import com.amazon.locker.system.enums.PackageStatus;
import com.amazon.locker.system.enums.Size;

import java.util.List;

public class Package {
    private int id;
    private List<Item> items;
    private Size size;
    private PackageStatus status;
    private String OTP;
    private Locker locker;

    Package(int id) {
        this.id = id;
    }
}
