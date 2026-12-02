package com.amazon.locker.system.account;

import com.amazon.locker.system.enums.AccountStatus;

import java.util.Date;

public abstract class User {
    private int id;
    private String username;
    private String password;
    private AccountStatus accountStatus;
    private Date createdDate;

    public void login() {
        System.out.println("Logged IN");
    }

    public void logout() {
        System.out.println("Logged OUT");
    }

    public boolean changePassword(String currentPassword, String newPassword) {
        if(!currentPassword.equals(this.password)) {
            System.out.println("The current password you have entered is incorrect");
            return false;
        }
        this.password = newPassword;
        return true;
    }

    public boolean deactivateAccount() {
        if(this.accountStatus == AccountStatus.ACTIVE) {
            this.accountStatus = AccountStatus.DEACTIVATED;
            return true;
        }
        return false;
    }
}
