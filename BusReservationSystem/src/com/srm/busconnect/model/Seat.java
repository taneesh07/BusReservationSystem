package com.srm.busconnect.model;

import java.io.Serializable;

public class Seat implements Serializable {
    private static final long serialVersionUID = 1L;

    public enum Status {
        AVAILABLE, BOOKED, SELECTED
    }

    private int seatNumber;
    private Status status;

    public Seat(int seatNumber, Status status) {
        this.seatNumber = seatNumber;
        this.status = status;
    }

    public int getSeatNumber() {
        return seatNumber;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }
}
