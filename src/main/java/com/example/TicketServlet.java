package com.example;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.*;

public class TicketServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        Booking b = RailwayStore.getBooking(request.getParameter("pnr"));
        if (b == null) { response.sendError(404, "Ticket not found."); return; }
        response.setContentType("text/html;charset=UTF-8");
        var out = response.getWriter();
        String ctx = request.getContextPath();
        out.println("<!DOCTYPE html><html><head><meta charset='UTF-8'><title>Booking Confirmation</title>"
                + "<link rel='stylesheet' href='" + ctx + "/style.css'></head><body><main class='container narrow'>");
        out.println("<h1>Booking Confirmed!</h1><div class='ticket'>");
        out.println("<h2>Railway Reservation</h2><p><strong>PNR:</strong> " + b.getPnr() + "</p>");
        out.println("<p><strong>Passenger:</strong> " + HtmlUtil.escape(b.getPassengerName()) + "</p>");
        out.println("<p><strong>Age:</strong> " + b.getAge() + "</p>");
        out.println("<p><strong>Train:</strong> " + HtmlUtil.escape(b.getTrainName()) + " (" + b.getTrainNumber() + ")</p>");
        out.println("<p><strong>Journey date:</strong> " + b.getJourneyDate() + "</p>");
        out.println("<p><strong>Seats:</strong> " + b.getSeats() + "</p>");
        out.println("<p><strong>Total fare:</strong> ₹" + b.getTotalFare() + "</p></div>");
        out.println("<p><a class='button' href='" + ctx + "/bookings'>View Bookings</a> "
                + "<a href='" + ctx + "/index.html'>Home</a></p></main></body></html>");
    }
}
