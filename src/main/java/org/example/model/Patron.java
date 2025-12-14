package org.example.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Patron {
    private String patronId;
    private String name;
    private String email;
    private String phoneNumber;
    private List<BorrowingRecord> borrowingHistory;
    private List<String> currentBorrowedBooks;
    private List<String> preferences;

    public Patron(String patronId, String name, String email, String phoneNumber) {
        this.patronId = patronId;
        this.name = name;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.borrowingHistory = new ArrayList<>();
        this.currentBorrowedBooks = new ArrayList<>();
        this.preferences = new ArrayList<>();
    }

    public String getPatronId() {
        return patronId;
    }

    public void setPatronId(String patronId) {
        this.patronId = patronId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public List<BorrowingRecord> getBorrowingHistory() {
        return new ArrayList<>(borrowingHistory);
    }

    public void addBorrowingRecord(BorrowingRecord record) {
        this.borrowingHistory.add(record);
    }

    public List<String> getCurrentBorrowedBooks() {
        return new ArrayList<>(currentBorrowedBooks);
    }

    public void addBorrowedBook(String isbn) {
        this.currentBorrowedBooks.add(isbn);
    }

    public void removeBorrowedBook(String isbn) {
        this.currentBorrowedBooks.remove(isbn);
    }

    public List<String> getPreferences() {
        return new ArrayList<>(preferences);
    }

    public void addPreference(String preference) {
        if (!this.preferences.contains(preference)) {
            this.preferences.add(preference);
        }
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Patron patron = (Patron) o;
        return Objects.equals(patronId, patron.patronId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(patronId);
    }

    @Override
    public String toString() {
        return "Patron{" +
                "patronId='" + patronId + '\'' +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", phoneNumber='" + phoneNumber + '\'' +
                '}';
    }
}

