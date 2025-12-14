package org.example.model;

import java.time.LocalDate;

public class Reservation {
    private String reservationId;
    private String isbn;
    private String patronId;
    private String branchId;
    private LocalDate reservationDate;
    private boolean isNotified;
    private boolean isFulfilled;

    public Reservation(String reservationId, String isbn, String patronId, String branchId, LocalDate reservationDate) {
        this.reservationId = reservationId;
        this.isbn = isbn;
        this.patronId = patronId;
        this.branchId = branchId;
        this.reservationDate = reservationDate;
        this.isNotified = false;
        this.isFulfilled = false;
    }

    public String getReservationId() {
        return reservationId;
    }

    public void setReservationId(String reservationId) {
        this.reservationId = reservationId;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public String getPatronId() {
        return patronId;
    }

    public void setPatronId(String patronId) {
        this.patronId = patronId;
    }

    public String getBranchId() {
        return branchId;
    }

    public void setBranchId(String branchId) {
        this.branchId = branchId;
    }

    public LocalDate getReservationDate() {
        return reservationDate;
    }

    public void setReservationDate(LocalDate reservationDate) {
        this.reservationDate = reservationDate;
    }

    public boolean isNotified() {
        return isNotified;
    }

    public void setNotified(boolean notified) {
        isNotified = notified;
    }

    public boolean isFulfilled() {
        return isFulfilled;
    }

    public void setFulfilled(boolean fulfilled) {
        isFulfilled = fulfilled;
    }

    @Override
    public String toString() {
        return "Reservation{" +
                "reservationId='" + reservationId + '\'' +
                ", isbn='" + isbn + '\'' +
                ", patronId='" + patronId + '\'' +
                ", branchId='" + branchId + '\'' +
                ", reservationDate=" + reservationDate +
                ", isNotified=" + isNotified +
                ", isFulfilled=" + isFulfilled +
                '}';
    }
}

