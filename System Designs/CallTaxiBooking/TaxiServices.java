import java.util.*;

public class TaxiServices{

    public static List<Taxi> taxis = new ArrayList<>();
    public static void addTaxi(Taxi t){
        taxis.add(t);
    }
    public static List<Taxi> checkAvailable(int time){
        List<Taxi> AvailableTaxi = new ArrayList<>();
        for(Taxi t: taxis){
            if(t.isAvailable(time)){
                AvailableTaxi.add(t);
            }
        }
        return AvailableTaxi;
    }
    public static Taxi findNearest(char pickup,List<Taxi> taxis1){
        List<Taxi> taxisNew = new ArrayList<>();
        for(Taxi t: taxis1) {
            if (t.getCurrentLocation() == pickup) {
                taxisNew.add(t);
            }
        }
        //Taxi allot;
        if(taxisNew.size() == 1){
            return taxisNew.get(0);
        }
        else if(taxisNew.size()>1){
            return checkEarnings(taxisNew);

        }
        else{
            return searchNearer(pickup,taxisNew,taxis1);
        }
    }

    public static Taxi searchNearer(char pickup,List<Taxi> Taxi2,List<Taxi> taxis1){
        int mini3 = 10;
        int routeNum = 0;
        for(Point p : RouteServices.routes){
            if(p.getRoute() == pickup) routeNum = p.getNumber();
        }
        for(Taxi t : taxis1){
            mini3 = Math.min(mini3,Math.abs(routeNum - RouteServices.getRouteNumber(t.getCurrentLocation())));
        }
        for(Taxi t : taxis1){
            if(Math.abs(routeNum - RouteServices.getRouteNumber(t.getCurrentLocation())) == mini3){
                Taxi2.add(t);
            }
        }
        return checkEarnings(Taxi2);
    }

    public static Taxi checkEarnings(List<Taxi> taxi1){
        int Mini = Integer.MAX_VALUE;
        Taxi ans = null;
        for(Taxi t: taxi1){
            int temp = Mini;
            Mini = Math.min(t.getEarnings(),Mini);
            if(Mini != temp){
                 ans = t;
            }
        }
        List<Taxi> filtered = new ArrayList<>();
        for(Taxi t: taxi1){
            if(t.getEarnings() == Mini){
                filtered.add(t);
            }
        }
        if(filtered.size() == 1) return ans;
        else{
            int Mini1 = 5;
            for(Taxi t: filtered){
                int temp1 = Mini1;
                Mini1 = Math.min(t.getTaxiId(),Mini1);
                if(Mini1 != temp1){
                    ans = t;
                }
            }
        }
        return ans;
    }

    public static void displayDetails(){
        for(Taxi t:taxis){
            System.out.println("Taxi-"+t.getTaxiId()+"     Total Earnings: Rs."+t.getEarnings());
            System.out.println("BookingID CustomerID From To PickupTime DropTime Amount");

            for (Booking b : t.getBookings()) {

                System.out.println(
                        b.getBookingId() + "         " +
                                b.getCustomerId() + "         " +
                                b.getPickupPoint() + "    " +
                                b.getDropPoint() + "    " +
                                b.getPickupTime() + "         " +
                                b.getDropTime() + "        " +
                                b.getAmount()
                );
            }

            System.out.println();
        }
    }

}