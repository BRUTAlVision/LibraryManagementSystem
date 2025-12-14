package org.example.observer;

import org.example.model.Reservation;

public interface Observer {
    void update(Reservation reservation);
}

