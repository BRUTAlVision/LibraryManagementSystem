package org.example.factory;

import org.example.model.Book;

public class BookFactory {
    public static Book createBook(String title, String author, String isbn, int publicationYear, String branchId) {
        return new Book(title, author, isbn, publicationYear, branchId);
    }
}

