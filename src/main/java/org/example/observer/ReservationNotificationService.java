package org.example.observer;

import org.example.model.Reservation;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayList;
import java.util.List;

public class ReservationNotificationService implements Subject {
    private static final Logger logger = LoggerFactory.getLogger(ReservationNotificationService.class);
    private List<Observer> observers;

    public ReservationNotificationService() {
        this.observers = new ArrayList<>();
    }

    @Override
    public void registerObserver(Observer observer) {
        observers.add(observer);
        logger.info("Observer registered: {}", observer.getClass().getSimpleName());
    }

    @Override
    public void removeObserver(Observer observer) {
        observers.remove(observer);
        logger.info("Observer removed: {}", observer.getClass().getSimpleName());
    }

    @Override
    public void notifyObservers(Reservation reservation) {
        logger.info("Notifying {} observers about reservation: {}", observers.size(), reservation.getReservationId());
        for (Observer observer : observers) {
            observer.update(reservation);
        }
    }
}

