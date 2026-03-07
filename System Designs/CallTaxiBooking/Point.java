import java.util.*;

public class Point{
    private char route;
    private int number;

    public Point(char route,int number){
        this.route = route;
        this.number = number;
    }
    public char getRoute(){
        return route;
    }
    public int getNumber(){
        return number;
    }
}