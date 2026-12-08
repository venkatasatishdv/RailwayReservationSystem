package com.example;

import java.io.IOException;
import java.time.LocalDate;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.*;

public class BookTicketServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        int trainNo;
        try { trainNo = Integer.parseInt(request.getParameter("train")); }
        catch (Exception ex) { response.sendError(400, "Invalid train number."); return; }

        Train train = RailwayStore.getTrain(trainNo);
        if (train == null) { response.sendError(404, "Train not found."); return; }

        response.setContentType("text/html;charset=UTF-8");
        var out = response.getWriter();
        String ctx = request.getContextPath();
        out.println("<!DOCTYPE html><html><head><meta charset='UTF-8'><title>Book Ticket</title>"
                + "<link rel='stylesheet' href='" + ctx + "/style.css'></head><body><main class='container narrow'>");
        out.println("<h1>Book Train Ticket</h1><div class='train-summary'><strong>"
                + HtmlUtil.escape(train.getName()) + " (" + train.getNumber() + ")</strong><br>"
                + HtmlUtil.escape(train.getSource()) + " → " + HtmlUtil.escape(train.getDestination())
                + "<br>Fare per seat: ₹" + train.getFare() + "</div>");
        out.println("<form method='post' action='" + ctx + "/book'>");
        out.println("<input type='hidden' name='train' value='" + trainNo + "'>");
        out.println("<label>Passenger name</label><input name='name' maxlength='80' required>");
        out.println("<label>Passenger age</label><input type='number' name='age' min='1' max='120' required>");
        out.println("<label>Journey date</label><input type='date' name='date' min='" + LocalDate.now()
                + "' required>");
        out.println("<label>Number of seats (1–6)</label><input type='number' name='seats' min='1' max='6' value='1' required>");
        out.println("<button type='submit'>Confirm Booking</button></form>");
        out.println("<p><a href='" + ctx + "/search'>Back to trains</a></p></main></body></html>");
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        try {
            int train = Integer.parseInt(request.getParameter("train"));
            String name = request.getParameter("name");
            int age = Integer.parseInt(request.getParameter("age"));
            LocalDate date = LocalDate.parse(request.getParameter("date"));
            int seats = Integer.parseInt(request.getParameter("seats"));
            if (name == null || name.trim().isEmpty()) throw new IllegalArgumentException("Passenger name is required.");
            if (age < 1 || age > 120) throw new IllegalArgumentException("Enter a valid age.");
            if (date.isBefore(LocalDate.now())) throw new IllegalArgumentException("Journey date cannot be in the past.");
            Booking booking = RailwayStore.book(train, name.trim(), age, date.toString(), seats);
            response.sendRedirect(request.getContextPath() + "/ticket?pnr=" + booking.getPnr());
        } catch (Exception ex) {
            response.setContentType("text/html;charset=UTF-8");
            response.getWriter().println("<h2>Booking could not be completed</h2><p>"
                    + HtmlUtil.escape(ex.getMessage()) + "</p><a href='search'>Back to trains</a>");
        }
    }
}
