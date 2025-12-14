package org.example.model;

import java.time.LocalDate;

public class BorrowingRecord {
    private String isbn;
    private String patronId;
    private LocalDate borrowDate;
    private LocalDate dueDate;
    private LocalDate returnDate;
    private String branchId;

    public BorrowingRecord(String isbn, String patronId, LocalDate borrowDate, LocalDate dueDate, String branchId) {
        this.isbn = isbn;
        this.patronId = patronId;
        this.borrowDate = borrowDate;
        this.dueDate = dueDate;
        this.branchId = branchId;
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

    public LocalDate getBorrowDate() {
        return borrowDate;
    }

    public void setBorrowDate(LocalDate borrowDate) {
        this.borrowDate = borrowDate;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }

    public LocalDate getReturnDate() {
        return returnDate;
    }

    public void setReturnDate(LocalDate returnDate) {
        this.returnDate = returnDate;
    }

    public String getBranchId() {
        return branchId;
    }

    public void setBranchId(String branchId) {
        this.branchId = branchId;
    }

    @Override
    public String toString() {
        return "BorrowingRecord{" +
                "isbn='" + isbn + '\'' +
                ", patronId='" + patronId + '\'' +
                ", borrowDate=" + borrowDate +
                ", dueDate=" + dueDate +
                ", returnDate=" + returnDate +
                ", branchId='" + branchId + '\'' +
                '}';
    }
}

