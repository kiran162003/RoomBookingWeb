<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="service.BookingSystem, model.Room, java.util.List" %>
<!DOCTYPE html>
<html>
<head>
    <title>View Rooms</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.1/dist/css/bootstrap.min.css">
</head>
<body>
<div class="container mt-5">
    <h2>Available Rooms</h2>
    <table class="table table-bordered mt-3">
        <thead>
            <tr>
                <th>Room ID</th>
                <th>Name</th>
                <th>Type</th>
            </tr>
        </thead>
        <tbody>
        <%
            BookingSystem system = new BookingSystem();
            List<Room> rooms = system.getAllRooms();

            if(rooms != null && !rooms.isEmpty()) {
                for(Room r : rooms) {
        %>
            <tr>
                <td><%= r.getRoomId() %></td>
                <td><%= r.getRoomName() %></td>
                <td><%= r.getRoomType() %></td>
            </tr>
        <%
                }
            } else {
        %>
            <tr>
                <td colspan="3" class="text-center">No rooms found.</td>
            </tr>
        <%
            }
        %>
        </tbody>
    </table>
    <a href="index.jsp" class="btn btn-primary">Back to Menu</a>
</div>
</body>
</html>
