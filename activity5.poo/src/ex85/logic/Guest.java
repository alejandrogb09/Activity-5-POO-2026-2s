package ex85.logic;

import java.util.Date;
import java.util.concurrent.TimeUnit;

public class Guest {

    private final String firstName;
    private final String lastName;
    private final int idNumber;
    private Date checkInDate;
    private Date checkOutDate;

    public Guest(String firstName, String lastName, int idNumber) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.idNumber = idNumber;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public int getIdNumber() {
        return idNumber;
    }

    public Date getCheckInDate() {
        return checkInDate;
    }

    public void setCheckInDate(Date checkInDate) {
        this.checkInDate = checkInDate;
    }

    public Date getCheckOutDate() {
        return checkOutDate;
    }

    public void setCheckOutDate(Date checkOutDate) {
        this.checkOutDate = checkOutDate;
    }

    public int getStayDays() {
        if (checkInDate == null || checkOutDate == null) {
            return 0;
        }
        long diffMillis = checkOutDate.getTime() - checkInDate.getTime();
        return (int) TimeUnit.MILLISECONDS.toDays(diffMillis);
    }
}