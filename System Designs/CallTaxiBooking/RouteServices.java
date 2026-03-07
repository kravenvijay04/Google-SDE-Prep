import java.util.*;

public class RouteServices{
    public static List<Point> routes = new ArrayList<>();
    public static void addRoute(Point point){
        routes.add(point);
    }

    public static int getRouteNumber(char ch){
        for(Point p : routes){
            if(ch == p.getRoute()){
                return p.getNumber();
            }
        }
        return -1;
    }
    public static int CalculateDropTime(char pickup, char drop, int time){
        int pickupNum = getRouteNumber(pickup);
        int dropNum = getRouteNumber(drop);

        int diff = Math.abs(pickupNum - dropNum);
        return time+diff;
    }

    public static int CalculateAmount(char pickup, char drop){
        int pickupNum = getRouteNumber(pickup);
        int dropNum = getRouteNumber(drop);

        int diff = Math.abs(pickupNum - dropNum);
        if (diff==1) return 200;
        else{
            return 200+((diff-1)*150);
        }
    }
}