package com.example;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.*;

public class CancelBookingServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String pnr = request.getParameter("pnr");
        boolean cancelled = RailwayStore.cancel(pnr);
        if (!cancelled) {
            response.sendError(HttpServletResponse.SC_NOT_FOUND, "Booking not found.");
            return;
        }
        response.sendRedirect(request.getContextPath() + "/bookings");
    }
}
