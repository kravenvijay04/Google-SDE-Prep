import java.util.*;
class Main{
    public static Scanner sc = new Scanner(System.in);
    public static void main(String[] args){
        Employee e1 = new Employee(1, "Sriram", 45, "Management", "CEO");
        Employee e2 = new Employee(2, "Mukund", 42, "HR", "HR Manager");
        Employee e3 = new Employee(3, "Sebastian", 38, "Finance", "Finance Manager");
        Employee e4 = new Employee(4, "Aashritha", 32, "Product Management", "Dev Manager");
        Employee e5 = new Employee(5, "Mohammad Rafi", 35, "HR", "HR Lead");
        Employee e6 = new Employee(6, "Anjali kumar", 29, "HR", "HR Assosciate");

        Services.addEmployee(e1);
        Services.addEmployee(e2);
        Services.addEmployee(e3);
        Services.addEmployee(e4);
        Services.addEmployee(e5);
        Services.addEmployee(e6);


        boolean exit = false;
        while(!exit){
            System.out.println("Employee Database Management");
            System.out.println("1.Show all Employee details");
            System.out.println("2.Search and Update");
            System.out.println("3.Remove Employee data");
            System.out.println("4.Exit");


            System.out.println("Enter the choice:");
            int n = sc.nextInt();
            //boolean exit1 = false;
            switch(n){
                case 1:
                    Services.showAllEmployees();
                    break;
                case 2:
                    Services.searchAndUpdate();
                    break;
                case 3:
                    Services.removeRecord();
                    break;
                case 4:
                    exit = true;
                    break;
            }
        }


    }

}