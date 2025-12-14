package org.example.factory;

import org.example.model.Patron;

public class PatronFactory {
    public static Patron createPatron(String patronId, String name, String email, String phoneNumber) {
        return new Patron(patronId, name, email, phoneNumber);
    }
}

