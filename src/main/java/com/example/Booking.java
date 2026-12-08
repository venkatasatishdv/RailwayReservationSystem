package com.example;

public class Booking {
    private final String pnr;
    private final int trainNumber;
    private final String trainName;
    private final String passengerName;
    private final int age;
    private final String journeyDate;
    private final int seats;
    private final int totalFare;

    public Booking(String pnr, int trainNumber, String trainName,
                   String passengerName, int age, String journeyDate,
                   int seats, int totalFare) {
        this.pnr = pnr;
        this.trainNumber = trainNumber;
        this.trainName = trainName;
        this.passengerName = passengerName;
        this.age = age;
        this.journeyDate = journeyDate;
        this.seats = seats;
        this.totalFare = totalFare;
    }

    public String getPnr() { return pnr; }
    public int getTrainNumber() { return trainNumber; }
    public String getTrainName() { return trainName; }
    public String getPassengerName() { return passengerName; }
    public int getAge() { return age; }
    public String getJourneyDate() { return journeyDate; }
    public int getSeats() { return seats; }
    public int getTotalFare() { return totalFare; }
}
