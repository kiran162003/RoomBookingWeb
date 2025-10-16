package service;

import model.Booking;
import model.Room;
import util.DBConnection;

import java.sql.*;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public class BookingSystem {

    // ----------------- Console Methods -----------------

    public void viewRooms() {
        List<Room> rooms = getAllRooms();
        if (rooms.isEmpty()) {
            System.out.println("No rooms found.");
        } else {
            rooms.forEach(System.out::println);
        }
    }

    public void viewBookings() {
        List<Booking> bookings = getAllBookings();
        if (bookings.isEmpty()) {
            System.out.println("No bookings found.");
        } else {
            bookings.forEach(System.out::println);
        }
    }

    // ----------------- JSP / DB Methods -----------------

    // Get all rooms from DB
    public List<Room> getAllRooms() {
        List<Room> rooms = new ArrayList<>();
        String query = "SELECT * FROM rooms";
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {

            while (rs.next()) {
                rooms.add(new Room(
                        rs.getInt("room_id"),
                        rs.getString("room_name"),
                        rs.getString("room_type")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return rooms;
    }

    // Get all bookings from DB
    public List<Booking> getAllBookings() {
        List<Booking> bookings = new ArrayList<>();
        String query = "SELECT b.booking_id, b.room_id, r.room_name, b.booked_by, b.date, b.start_time, b.end_time " +
                       "FROM bookings b JOIN rooms r ON b.room_id = r.room_id";

        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {

            while (rs.next()) {
                bookings.add(new Booking(
                        rs.getInt("booking_id"),
                        rs.getInt("room_id"),
                        rs.getString("booked_by"),
                        rs.getDate("date").toLocalDate(),
                        rs.getTime("start_time").toLocalTime(),
                        rs.getTime("end_time").toLocalTime()
                ));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return bookings;
    }

    // Book a room
    public boolean bookRoom(int roomId, String bookedBy, LocalDate date, LocalTime start, LocalTime end) {
        String checkQuery = "SELECT * FROM bookings WHERE room_id=? AND date=? AND NOT (end_time <= ? OR start_time >= ?)";
        String insertQuery = "INSERT INTO bookings (room_id, booked_by, date, start_time, end_time) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement checkStmt = conn.prepareStatement(checkQuery);
             PreparedStatement insertStmt = conn.prepareStatement(insertQuery)) {

            checkStmt.setInt(1, roomId);
            checkStmt.setDate(2, Date.valueOf(date));
            checkStmt.setTime(3, Time.valueOf(start));
            checkStmt.setTime(4, Time.valueOf(end));

            ResultSet rs = checkStmt.executeQuery();
            if (rs.next()) {
                System.out.println("❌ Room is not available for this time slot!");
                return false;
            }

            insertStmt.setInt(1, roomId);
            insertStmt.setString(2, bookedBy);
            insertStmt.setDate(3, Date.valueOf(date));
            insertStmt.setTime(4, Time.valueOf(start));
            insertStmt.setTime(5, Time.valueOf(end));
            insertStmt.executeUpdate();

            System.out.println("✅ Room booked successfully!");
            return true;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Cancel booking by bookingId (for JSP)
    public boolean cancelBooking(int bookingId) {
        String deleteQuery = "DELETE FROM bookings WHERE booking_id=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(deleteQuery)) {

            stmt.setInt(1, bookingId);
            int rows = stmt.executeUpdate();
            return rows > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Cancel booking by roomId, bookedBy, date (for console)
    public boolean cancelBooking(int roomId, String bookedBy, LocalDate date) {
        String deleteQuery = "DELETE FROM bookings WHERE room_id=? AND booked_by=? AND date=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(deleteQuery)) {

            stmt.setInt(1, roomId);
            stmt.setString(2, bookedBy);
            stmt.setDate(3, Date.valueOf(date));
            int rows = stmt.executeUpdate();
            if(rows > 0){
                System.out.println("✅ Booking cancelled successfully!");
                return true;
            } else {
                System.out.println("⚠️ Booking not found!");
                return false;
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
