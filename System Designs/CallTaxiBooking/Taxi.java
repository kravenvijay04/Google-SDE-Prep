import java.util.*;

public class Taxi{
    private int TaxiId;
    private int Earnings;
    private List<Booking> bookings;
    private char currentLocation;
    private int freeTime;
    public Taxi(int TaxiId){
        this.TaxiId = TaxiId;
        this.Earnings = 0;
        this.currentLocation = 'A';
        this.freeTime = 0;
        this.bookings = new ArrayList<>();
    }
    public int getTaxiId(){
        return TaxiId;
    }
    public int getEarnings(){
        return Earnings;
    }
    public int getFreeTime(){
        return freeTime;
    }
    public List<Booking> getBookings(){
        return bookings;
    }
    public char getCurrentLocation(){
        return currentLocation;
    }
    public void updateCurrentLocation(char currentLocation){
        this.currentLocation = currentLocation;
    }
    public void updateEarnings(int fare){
        this.Earnings += fare;
    }
    public void addBookings(Booking book){
        bookings.add(book);
    }
    public void updateFreeTime(int freeTime){
        this.freeTime = freeTime;
    }
    public boolean isAvailable(int pickupTime) {
        return freeTime <= pickupTime;
    }

}