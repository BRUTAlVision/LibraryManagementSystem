package org.example.observer;

import org.example.model.Reservation;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class PatronNotificationObserver implements Observer {
    private static final Logger logger = LoggerFactory.getLogger(PatronNotificationObserver.class);

    @Override
    public void update(Reservation reservation) {
        if (!reservation.isNotified() && !reservation.isFulfilled()) {
            logger.info("Notification sent to patron {}: Book with ISBN {} is now available at branch {}",
                    reservation.getPatronId(), reservation.getIsbn(), reservation.getBranchId());
            reservation.setNotified(true);
        }
    }
}

