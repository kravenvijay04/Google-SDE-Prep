import java.util.*;
public class MainApp{
    public static Scanner sc = new Scanner(System.in);
    public static void main(String [] args){
        TaxiServices.addTaxi(new Taxi(1));
        TaxiServices.addTaxi(new Taxi(2));
        TaxiServices.addTaxi(new Taxi(3));
        TaxiServices.addTaxi(new Taxi(4));

        RouteServices.addRoute(new Point('A',1));
        RouteServices.addRoute(new Point('B',2));
        RouteServices.addRoute(new Point('C',3));
        RouteServices.addRoute(new Point('D',4));
        RouteServices.addRoute(new Point('E',5));
        RouteServices.addRoute(new Point('F',6));

//        System.out.println(RouteServices.routes.get(2).getRoute());
        boolean exit = false;
        while(!exit){
            System.out.println("Call Taxi Booking Application");
            System.out.println("1.Book Call Taxi");
            System.out.println("2.Display Taxi Details");
            System.out.println("3.Exit");


            System.out.println("Enter the choice:");
            int n = sc.nextInt();
            sc.nextLine();
            //boolean exit1 = false;
            switch(n){
                case 1:
                    System.out.println("Customer ID: ");
                    int Id = sc.nextInt();
                    sc.nextLine();
                    System.out.println("Pickup Point: ");
                    String p = sc.nextLine();
                    char pick = p.charAt(0);
                    System.out.println("Drop Point: ");
                    String d = sc.nextLine();
                    char drop = d.charAt(0);
                    System.out.println("Pickup Time: ");
                    int time = sc.nextInt();
                    sc.nextLine();
                    BookingServices.createBooking(Id,pick,drop,time);
                    break;
                case 2:
                    TaxiServices.displayDetails();
                    break;
                case 3:
                    exit = true;
                    break;
            }
        }

    }
}