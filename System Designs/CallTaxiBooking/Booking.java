import java.util.*;

class Booking {

    private static int idCounter = 1;

    private int bookingId;
    private int customerId;
    private int taxiId;
    private char pickupPoint;
    private char dropPoint;
    private int pickupTime;
    private int dropTime;
    private int amount;
    private BookingStatus status;

    public Booking(int customerId, int taxiId, char pickupPoint, char dropPoint,
                   int pickupTime, int dropTime, int amount) {

        this.bookingId = idCounter++;
        this.customerId = customerId;
        this.taxiId = taxiId;
        this.pickupPoint = pickupPoint;
        this.dropPoint = dropPoint;
        this.pickupTime = pickupTime;
        this.dropTime = dropTime;
        this.amount = amount;
        this.status = BookingStatus.BOOKED;
    }

    public int getBookingId() {
        return bookingId;
    }

    public int getCustomerId() {
        return customerId;
    }

    public char getPickupPoint() {
        return pickupPoint;
    }

    public char getDropPoint() {
        return dropPoint;
    }

    public int getPickupTime() {
        return pickupTime;
    }

    public int getDropTime() {
        return dropTime;
    }

    public int getAmount() {
        return amount;
    }

    public BookingStatus getStatus() {
        return status;
    }
}