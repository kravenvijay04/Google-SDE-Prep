import java.util.*;
// public Booking(int customerId, int taxiId, char pickupPoint, char dropPoint,
//                   int pickupTime, int dropTime, int amount) {
public class BookingServices{
    public static List<Booking> bookings = new ArrayList<>();

    public static void createBooking(int custId, char pickup, char drop, int time){
        List<Taxi> AvailableTaxis = TaxiServices.checkAvailable(time);
        if(AvailableTaxis.size()==0){
            System.out.println("No Taxis Available");
            return;
        }
        Taxi AllotedTaxi = TaxiServices.findNearest(pickup,AvailableTaxis);
        int dropTime = RouteServices.CalculateDropTime(pickup,drop,time);
        int amount = RouteServices.CalculateAmount(pickup,drop);
        Booking booked = new Booking(custId,AllotedTaxi.getTaxiId(),pickup,drop,time,dropTime,amount);
        bookings.add(booked);
        AllotedTaxi.updateCurrentLocation(drop);
        AllotedTaxi.updateEarnings(amount);
        AllotedTaxi.addBookings(booked);
        AllotedTaxi.updateFreeTime(dropTime);
        System.out.println("Taxi can be alloted");
        System.out.println("Taxi-"+AllotedTaxi.getTaxiId()+"is Allotted");
    }



}