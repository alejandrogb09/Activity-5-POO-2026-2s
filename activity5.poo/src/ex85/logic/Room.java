package ex85.logic;

public class Room {

    private final int roomNumber;
    private boolean available;
    private final double dailyRate;
    private Guest guest;

    public Room(int roomNumber, boolean available, double dailyRate) {
        this.roomNumber = roomNumber;
        this.available = available;
        this.dailyRate = dailyRate;
    }

    public int getRoomNumber() {
        return roomNumber;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public double getDailyRate() {
        return dailyRate;
    }

    public Guest getGuest() {
        return guest;
    }

    public void setGuest(Guest guest) {
        this.guest = guest;
    }
}