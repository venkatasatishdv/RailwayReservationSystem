package com.example;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.*;

public class SearchTrainServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        var out = response.getWriter();
        String ctx = request.getContextPath();
        String source = request.getParameter("source");
        String destination = request.getParameter("destination");

        out.println("<!DOCTYPE html><html><head><meta charset='UTF-8'><title>Train Search</title>"
                + "<link rel='stylesheet' href='" + ctx + "/style.css'></head><body><main class='container'>");
        out.println("<h1>Available Trains</h1><p><a href='" + ctx + "/index.html'>Home</a></p>");
        out.println("<form class='search-form' method='get' action='" + ctx + "/search'>"
                + "<label>From</label><input name='source' value='" + HtmlUtil.escape(source) + "' placeholder='e.g. Visakhapatnam'>"
                + "<label>To</label><input name='destination' value='" + HtmlUtil.escape(destination) + "' placeholder='e.g. Hyderabad'>"
                + "<button type='submit'>Search Trains</button></form>");
        out.println("<div class='table-wrap'><table><tr><th>Train No.</th><th>Train Name</th><th>From</th>"
                + "<th>To</th><th>Departure</th><th>Arrival</th><th>Fare / Seat</th><th>Action</th></tr>");
        var trains = RailwayStore.search(source, destination);
        for (Train t : trains) {
            out.println("<tr><td>" + t.getNumber() + "</td><td>" + HtmlUtil.escape(t.getName())
                    + "</td><td>" + HtmlUtil.escape(t.getSource()) + "</td><td>"
                    + HtmlUtil.escape(t.getDestination()) + "</td><td>" + t.getDeparture()
                    + "</td><td>" + t.getArrival() + "</td><td>₹" + t.getFare()
                    + "</td><td><a class='button small' href='" + ctx + "/book?train="
                    + t.getNumber() + "'>Book</a></td></tr>");
        }
        if (trains.isEmpty()) out.println("<tr><td colspan='8'>No matching demo trains found. Try clearing the filters.</td></tr>");
        out.println("</table></div><p class='note'>Demo timetable and fares only; not live railway data.</p></main></body></html>");
    }
}
