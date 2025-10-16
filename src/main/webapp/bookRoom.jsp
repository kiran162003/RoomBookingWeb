<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="service.BookingSystem, java.time.LocalDate, java.time.LocalTime, java.time.format.DateTimeFormatter" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Book Room</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.1/dist/css/bootstrap.min.css">
</head>
<body>
<div class="container mt-5">
    <h2>Book a Room</h2>
    <form method="post" action="bookRoom.jsp">
        <div class="mb-3">
            <label>Room ID:</label>
            <input type="number" name="roomId" class="form-control" required>
        </div>
        <div class="mb-3">
            <label>Your Name:</label>
            <input type="text" name="name" class="form-control" required>
        </div>
        <div class="mb-3">
            <label>Date (dd-MM-yyyy):</label>
            <input type="text" name="date" class="form-control" placeholder="e.g., 12-01-2025" required>
        </div>
        <div class="mb-3">
            <label>Start Time (HH:mm):</label>
            <input type="text" name="startTime" class="form-control" placeholder="e.g., 14:00" required>
        </div>
        <div class="mb-3">
            <label>End Time (HH:mm):</label>
            <input type="text" name="endTime" class="form-control" placeholder="e.g., 15:30" required>
        </div>
        <button type="submit" class="btn btn-success">Book Room</button>
        <a href="index.jsp" class="btn btn-primary">Back</a>
    </form>

    <%
        if(request.getMethod().equalsIgnoreCase("POST")){
            try {
                int roomId = Integer.parseInt(request.getParameter("roomId"));
                String name = request.getParameter("name");
                String dateStr = request.getParameter("date");
                String startStr = request.getParameter("startTime");
                String endStr = request.getParameter("endTime");

                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
                LocalDate date = LocalDate.parse(dateStr, formatter);
                LocalTime start = LocalTime.parse(startStr);
                LocalTime end = LocalTime.parse(endStr);

                BookingSystem system = new BookingSystem();
                boolean booked = system.bookRoom(roomId, name, date, start, end);

                if(booked){
                    out.println("<div class='alert alert-success mt-3'>✅ Room booked successfully!</div>");
                } else {
                    out.println("<div class='alert alert-danger mt-3'>❌ Room not available for this time slot.</div>");
                }

            } catch(Exception e) {
                out.println("<div class='alert alert-warning mt-3'>⚠️ Invalid input. Please check date and time formats.</div>");
            }
        }
    %>
</div>
</body>
</html>
