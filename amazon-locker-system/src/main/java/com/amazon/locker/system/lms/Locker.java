package com.amazon.locker.system.lms;

import com.amazon.locker.system.enums.LockerState;
import com.amazon.locker.system.enums.LockerStatus;
import com.amazon.locker.system.enums.Size;

import java.util.Calendar;
import java.util.Date;

public class Locker {
    private int id;
    private Size size;
    private LockerStatus status;
    private LockerState state;
    private Date expirationDate;

    Locker(int id) {
        this.id = id;
    }

    public boolean openLocker() {
        if(state == LockerState.OPEN) {
            return false;
        }

        state = LockerState.OPEN;
        return true;
    }

    public boolean closeLocker() {
        if(state == LockerState.CLOSED) {
            return false;
        }

        state = LockerState.CLOSED;
        return true;
    }

    public boolean reserveLocker(Date startDate) {
        Calendar end = Calendar.getInstance();
        end.setTime(startDate);
        end.add(Calendar.DAY_OF_MONTH, 3);
        expirationDate = end.getTime();
        return true;
    }
}
