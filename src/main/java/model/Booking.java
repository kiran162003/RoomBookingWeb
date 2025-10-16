package model;

import java.time.LocalDate;
import java.time.LocalTime;

public class Booking {
    private int bookingId;
    private int roomNumber;
    private String guestName;
    private LocalDate checkInDate;
    private LocalTime startTime;
    private LocalTime endTime;
    private String roomName; // New field

    public Booking(int bookingId, int roomNumber, String guestName,
                   LocalDate checkInDate, LocalTime startTime, LocalTime endTime) {
        this.bookingId = bookingId;
        this.roomNumber = roomNumber;
        this.guestName = guestName;
        this.checkInDate = checkInDate;
        this.startTime = startTime;
        this.endTime = endTime;
    }

    public int getBookingId() { return bookingId; }
    public int getRoomNumber() { return roomNumber; }
    public String getGuestName() { return guestName; }
    public LocalDate getCheckInDate() { return checkInDate; }
    public LocalTime getStartTime() { return startTime; }
    public LocalTime getEndTime() { return endTime; }
    public String getRoomName() { return roomName; }
    public void setRoomName(String roomName) { this.roomName = roomName; }

    @Override
    public String toString() {
        return "BookingID: " + bookingId + " | Room: " + roomNumber + " | Guest: " + guestName +
               " | Room Name: " + roomName + " | Date: " + checkInDate + " | Time: " + startTime + "-" + endTime;
    }
}
