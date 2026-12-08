package com.example;

public class Train {
    private final int number;
    private final String name;
    private final String source;
    private final String destination;
    private final String departure;
    private final String arrival;
    private final int fare;
    private final int totalSeats;

    public Train(int number, String name, String source, String destination,
                 String departure, String arrival, int fare, int totalSeats) {
        this.number = number;
        this.name = name;
        this.source = source;
        this.destination = destination;
        this.departure = departure;
        this.arrival = arrival;
        this.fare = fare;
        this.totalSeats = totalSeats;
    }

    public int getNumber() { return number; }
    public String getName() { return name; }
    public String getSource() { return source; }
    public String getDestination() { return destination; }
    public String getDeparture() { return departure; }
    public String getArrival() { return arrival; }
    public int getFare() { return fare; }
    public int getTotalSeats() { return totalSeats; }
}
