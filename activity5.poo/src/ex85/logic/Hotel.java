package ex85.logic;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Hotel {

    public static final int TOTAL_ROOMS = 10;
    public static final double STANDARD_RATE = 120000.0;
    public static final double SUPERIOR_RATE = 160000.0;

    private final List<Room> rooms;

    public Hotel() {
        this.rooms = new ArrayList<>();
        for (int i = 1; i <= TOTAL_ROOMS; i++) {
            double rate = (i <= 5) ? STANDARD_RATE : SUPERIOR_RATE;
            rooms.add(new Room(i, true, rate));
        }
    }

    public List<Room> getRooms() {
        return rooms;
    }

    public Room getRoomByNumber(int roomNumber) {
        for (Room room : rooms) {
            if (room.getRoomNumber() == roomNumber) {
                return room;
            }
        }
        return null;
    }

    public boolean isRoomOccupied(int roomNumber) {
        Room room = getRoomByNumber(roomNumber);
        return room != null && !room.isAvailable();
    }

    public String getCheckInDateFormatted(int roomNumber) {
        Room room = getRoomByNumber(roomNumber);
        if (room == null || room.getGuest() == null || room.getGuest().getCheckInDate() == null) {
            return "";
        }
        Date checkIn = room.getGuest().getCheckInDate();
        DateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
        return formatter.format(checkIn);
    }

    public void checkInGuest(int roomNumber, Guest guest, Date checkInDate) {
        Room room = getRoomByNumber(roomNumber);
        if (room != null) {
            guest.setCheckInDate(checkInDate);
            room.setGuest(guest);
            room.setAvailable(false);
        }
    }

    public void checkOutGuest(int roomNumber) {
        Room room = getRoomByNumber(roomNumber);
        if (room != null) {
            room.setGuest(null);
            room.setAvailable(true);
        }
    }
}