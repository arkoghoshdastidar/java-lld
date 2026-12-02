package com.amazon.locker.system.lms;

import java.util.List;
import java.util.PriorityQueue;

public class LockerManagementSystem {
    private List<LockerLocation> lockerLocation;
    private List<List<Integer>> graph;

    public PriorityQueue<LockerLocation> getNearestAvailableLockers(LockerLocation lockerLocation) {
        return new PriorityQueue<>();
    }
}
