package model;

public class Room {
    private int roomId;
    private String roomName;
    private String roomType; // Classroom or Auditorium

    public Room(int roomId, String roomName, String roomType) {
        this.roomId = roomId;
        this.roomName = roomName;
        this.roomType = roomType;
    }

    public int getRoomId() {
        return roomId;
    }

    public String getRoomName() {
        return roomName;
    }

    public String getRoomType() {
        return roomType;
    }

    @Override
    public String toString() {
        return roomId + " - " + roomName + " (" + roomType + ")";
    }
}
