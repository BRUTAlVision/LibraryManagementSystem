package org.example.model;

import java.util.HashMap;
import java.util.Map;

public class LibraryBranch {
    private String branchId;
    private String name;
    private String address;
    private Map<String, Book> books;

    public LibraryBranch(String branchId, String name, String address) {
        this.branchId = branchId;
        this.name = name;
        this.address = address;
        this.books = new HashMap<>();
    }

    public String getBranchId() {
        return branchId;
    }

    public void setBranchId(String branchId) {
        this.branchId = branchId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public Map<String, Book> getBooks() {
        return new HashMap<>(books);
    }

    public void addBook(Book book) {
        this.books.put(book.getIsbn(), book);
    }

    public void removeBook(String isbn) {
        this.books.remove(isbn);
    }

    public Book getBook(String isbn) {
        return this.books.get(isbn);
    }

    @Override
    public String toString() {
        return "LibraryBranch{" +
                "branchId='" + branchId + '\'' +
                ", name='" + name + '\'' +
                ", address='" + address + '\'' +
                '}';
    }
}

