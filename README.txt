RAILWAY RESERVATION SYSTEM - WITHOUT DATABASE

Project type:
- Java 17+
- Maven WAR project
- Jakarta Servlet 6.1
- Apache Tomcat 11
- No database, no JDBC, no MySQL

Features:
1. Search sample trains by source and destination
2. View train number, route, times and sample fare
3. Book a ticket for 1 to 6 seats
4. Generate a demo PNR
5. View bookings
6. Cancel a booking

IMPORTANT LIMITATIONS:
- This is an educational demonstration, not connected to Indian Railways or IRCTC.
- Train names, routes, timings, fares and seat counts are sample data only.
- Data is held in Java memory. Bookings are lost when the application/Tomcat restarts.
- There is no real payment, live seat availability, identity verification or official ticket.

RUN:
1. Extract the ZIP.
2. Open the RailwayReservationSystem folder in VS Code.
3. Ensure JDK 17+ and Maven are installed.
4. Open a terminal in the folder containing pom.xml.
5. Run: mvn clean package
6. Find target/RailwayReservationSystem.war.
7. Copy the WAR into Tomcat 11's webapps folder.
8. Start Tomcat.
9. Visit http://localhost:8080/RailwayReservationSystem/

If Tomcat uses another port, replace 8080 with your configured port.
