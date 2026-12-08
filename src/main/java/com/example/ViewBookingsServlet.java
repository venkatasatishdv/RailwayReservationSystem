package com.example;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.*;

public class ViewBookingsServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        var out = response.getWriter();
        String ctx = request.getContextPath();
        out.println("<!DOCTYPE html><html><head><meta charset='UTF-8'><title>Bookings</title>"
                + "<link rel='stylesheet' href='" + ctx + "/style.css'></head><body><main class='container'>");
        out.println("<h1>Booked Tickets</h1><p><a href='" + ctx + "/index.html'>Home</a></p>");
        out.println("<div class='table-wrap'><table><tr><th>PNR</th><th>Passenger</th><th>Train</th>"
                + "<th>Journey Date</th><th>Seats</th><th>Total Fare</th><th>Action</th></tr>");
        var bookings = RailwayStore.getBookings();
        for (Booking b : bookings) {
            out.println("<tr><td>" + b.getPnr() + "</td><td>" + HtmlUtil.escape(b.getPassengerName())
                    + "</td><td>" + HtmlUtil.escape(b.getTrainName()) + "</td><td>" + b.getJourneyDate()
                    + "</td><td>" + b.getSeats() + "</td><td>₹" + b.getTotalFare() + "</td><td>");
            out.println("<form class='inline' method='post' action='" + ctx + "/cancel' "
                    + "onsubmit=\"return confirm('Cancel this booking?')\"><input type='hidden' name='pnr' value='"
                    + b.getPnr() + "'><button class='danger' type='submit'>Cancel</button></form></td></tr>");
        }
        if (bookings.isEmpty()) out.println("<tr><td colspan='7'>No bookings yet.</td></tr>");
        out.println("</table></div><p class='note'>These are demo bookings stored only in memory.</p></main></body></html>");
    }
}
