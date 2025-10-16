<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="java.util.*, service.BookingSystem, model.Booking" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>View Bookings</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.1/dist/css/bootstrap.min.css">
</head>
<body>
<div class="container mt-5">
    <h2>All Bookings</h2>
    <table class="table table-bordered mt-3">
        <thead>
            <tr>
                <th>Booking ID</th>
                <th>Guest Name</th>
                <th>Room Number</th>
                <th>Date</th>
                <th>Start Time</th>
                <th>End Time</th>
            </tr>
        </thead>
        <tbody>
        <%
            BookingSystem system = new BookingSystem();
            List<Booking> bookings = system.getAllBookings(); // Returns List<Booking>

            if (bookings != null && !bookings.isEmpty()) {
                for (Booking b : bookings) {
        %>
            <tr>
                <td><%= b.getBookingId() %></td>
                <td><%= b.getGuestName() %></td>
                <td><%= b.getRoomNumber() %></td>
                <td><%= b.getCheckInDate() %></td>
                <td><%= b.getStartTime() %></td>
                <td><%= b.getEndTime() %></td>
            </tr>
        <%
                }
            } else {
        %>
            <tr>
                <td colspan="6" class="text-center">No bookings found.</td>
            </tr>
        <%
            }
        %>
        </tbody>
    </table>
    <a href="index.jsp" class="btn btn-primary">Back to Home</a>
</div>
</body>
</html>
