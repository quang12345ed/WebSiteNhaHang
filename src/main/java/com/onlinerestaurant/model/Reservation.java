package com.onlinerestaurant.model;

import java.time.LocalDateTime;

public class Reservation {
    private int reservationId;
    private int userId;
    private LocalDateTime dateTime;
    private int people;

    public int getReservationId() { return reservationId; }
    public void setReservationId(int reservationId) { this.reservationId = reservationId; }

    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }

    public LocalDateTime getDateTime() { return dateTime; }
    public void setDateTime(LocalDateTime dateTime) { this.dateTime = dateTime; }

    public int getPeople() { return people; }
    public void setPeople(int people) { this.people = people; }
}
