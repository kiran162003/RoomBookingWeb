<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="service.BookingSystem" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Cancel Booking</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.1/dist/css/bootstrap.min.css">
</head>
<body>
<div class="container mt-5">
    <h2>Cancel a Booking</h2>

    <form method="post" action="cancelBooking.jsp">
        <div class="mb-3">
            <label>Booking ID:</label>
            <input type="number" name="bookingId" class="form-control" required>
        </div>
        <button type="submit" class="btn btn-danger">Cancel Booking</button>
        <a href="index.jsp" class="btn btn-primary">Back to Home</a>
    </form>

    <%
        if(request.getMethod().equalsIgnoreCase("POST")){
            int bookingId = Integer.parseInt(request.getParameter("bookingId"));

            BookingSystem system = new BookingSystem();
            boolean success = system.cancelBooking(bookingId);

            if(success){
                out.println("<div class='alert alert-success mt-3'>Booking ID " + bookingId + " cancelled successfully.</div>");
            } else {
                out.println("<div class='alert alert-warning mt-3'>Booking ID " + bookingId + " not found.</div>");
            }
        }
    %>
</div>
</body>
</html>
