package com.example;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public class RailwayStore {
    private static final List<Train> TRAINS = List.of(
        new Train(12727, "Godavari Express", "Visakhapatnam", "Hyderabad", "17:20", "06:15", 650, 100),
        new Train(12738, "Goutami Express", "Kakinada", "Hyderabad", "19:00", "07:10", 590, 80),
        new Train(12805, "Janmabhoomi Express", "Visakhapatnam", "Secunderabad", "06:20", "20:10", 520, 90),
        new Train(17219, "Machilipatnam Express", "Visakhapatnam", "Bengaluru", "15:30", "10:00", 780, 70),
        new Train(12774, "Shalimar Express", "Secunderabad", "Visakhapatnam", "18:00", "07:30", 620, 85)
    );

    private static final Map<String, Booking> BOOKINGS = new ConcurrentHashMap<>();
    private static final Map<Integer, Integer> BOOKED_SEATS = new ConcurrentHashMap<>();

    private RailwayStore() {}

    public static List<Train> search(String source, String destination) {
        List<Train> matches = new ArrayList<>();
        for (Train train : TRAINS) {
            boolean sourceMatches = source == null || source.isBlank()
                    || train.getSource().equalsIgnoreCase(source.trim());
            boolean destinationMatches = destination == null || destination.isBlank()
                    || train.getDestination().equalsIgnoreCase(destination.trim());
            if (sourceMatches && destinationMatches) matches.add(train);
        }
        return matches;
    }

    public static Train getTrain(int number) {
        for (Train train : TRAINS) {
            if (train.getNumber() == number) return train;
        }
        return null;
    }

    public static synchronized Booking book(int trainNumber, String passengerName,
            int age, String journeyDate, int seats) {
        Train train = getTrain(trainNumber);
        if (train == null) throw new IllegalArgumentException("Train not found.");
        int alreadyBooked = BOOKED_SEATS.getOrDefault(trainNumber, 0);
        if (seats < 1 || seats > 6) throw new IllegalArgumentException("You can book 1 to 6 seats at a time.");
        if (alreadyBooked + seats > train.getTotalSeats())
            throw new IllegalArgumentException("Not enough demo seats are available on this train.");

        String pnr = UUID.randomUUID().toString().replace("-", "").substring(0, 10).toUpperCase();
        Booking booking = new Booking(pnr, trainNumber, train.getName(),
                passengerName, age, journeyDate, seats, train.getFare() * seats);
        BOOKINGS.put(pnr, booking);
        BOOKED_SEATS.put(trainNumber, alreadyBooked + seats);
        return booking;
    }

    public static List<Booking> getBookings() {
        return new ArrayList<>(BOOKINGS.values());
    }

    public static Booking getBooking(String pnr) {
        return pnr == null ? null : BOOKINGS.get(pnr.trim().toUpperCase());
    }

    public static synchronized boolean cancel(String pnr) {
        Booking booking = BOOKINGS.remove(pnr == null ? "" : pnr.trim().toUpperCase());
        if (booking == null) return false;
        BOOKED_SEATS.compute(booking.getTrainNumber(),
                (key, value) -> Math.max(0, (value == null ? 0 : value) - booking.getSeats()));
        return true;
    }
}
