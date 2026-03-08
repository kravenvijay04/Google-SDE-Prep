import java.util.*;

public class Services{
     private static List<Employee> emp = new ArrayList<>();
     private static List<Filter> filters = new ArrayList<>();
     public static void addEmployee(Employee e){
         emp.add(e);
    }

    public static void showAllEmployees(){
         for(Employee e : emp){
             e.display();
         }
    }
    private static List<Employee> filtered = new ArrayList<>();
    public static void showFilteredRecords(){
        if(!filtered.isEmpty()){
            for(Employee i : filtered){
                i.display();
            }
            return;
        }
         List<Employee> temp = new ArrayList<>(emp);
         for(Filter f : filters){
             List<Employee> temp1 = new ArrayList<>();
             for(Employee t : temp){
                 if(f.getField().equals("department") && f.getOperator().equals("==") && t.getDepartment().equals((String) f.getValue())){
                     temp1.add(t);
                 }
                 if(f.getField().equals("age") && f.getOperator().equals("==") && t.getAge() == ((int) f.getValue()) ){
                     temp1.add(t);
                 }
                 if(f.getField().equalsIgnoreCase("designation") &&
                         f.getOperator().equals("==") &&
                         t.getDesignation().equalsIgnoreCase((String) f.getValue())){
                     temp1.add(t);
                 }
                 if(f.getField().equalsIgnoreCase("manager") &&
                         f.getOperator().equals("==") &&
                         t.getManager() != null &&
                         t.getManager().getName().equalsIgnoreCase((String) f.getValue())){
                     temp1.add(t);
                 }
                 if(f.getField().equalsIgnoreCase("name") &&
                         f.getOperator().equals("==") &&
                         t.getName().equalsIgnoreCase((String) f.getValue())){
                     temp1.add(t);
                 }
                 if(f.getField().equalsIgnoreCase("id") &&
                         f.getOperator().equals("==") &&
                         t.getId() == (Integer) f.getValue()){
                     temp1.add(t);
                 }
                 if(f.getField().equalsIgnoreCase("manager") &&
                         f.getOperator().equals("==") &&
                         f.getValue().equals("none") &&
                         t.getManager() == null){
                     temp1.add(t);
                 }
             }
             temp = temp1;
         }
         filtered = temp;
         for(Employee t : filtered){
             t.display();
         }
         filters.clear();
    }

    public static void update(String field, Object val){
        for(Employee e: filtered){
            if(field.equals("age")){
                e.setAge((int) val);
            }
        }
    }

    public static void removeRecord(){
        System.out.println("Enter ID:");
        int empId = Main.sc.nextInt();

        Employee empRemove;
        for(Employee e : emp){
            if(e.getId() == empId){
                empRemove = e;
                break;
            }
        }
        List<Employee> changeSub = e.getSubordinates();
        Employee chnageManager = e.getManager();
        for(Employee e : emp){
            if(e.getId() == empId){
                emp.remove(e);
                break;
            }
        }

    }

    public static void searchAndUpdate(){
         boolean exit = false;
         while(!exit){
             System.out.println("1. Add Criteria");
             System.out.println("2. Show Filtered Record");
             System.out.println("3. Update data");
             System.out.println("4. Exit from update and Search");

             int n = Main.sc.nextInt();
             Main.sc.nextLine();
             switch(n){
                 case 1:
                     System.out.println("Enter Field:");
                     String field = Main.sc.nextLine();
                     System.out.println("Enter operator:");
                     String operator = Main.sc.nextLine();
                     System.out.println("Enter value:");
                     String input = Main.sc.nextLine();

                     Object value;

                     if(field.equalsIgnoreCase("age") || field.equalsIgnoreCase("id")){
                         value = Integer.parseInt(input);
                     }else{
                         value = input;
                     }
                     filters.add(new Filter(field,operator,value));
                     break;
                 case 2:
                     showFilteredRecords();
                     break;
                 case 3:
                     System.out.println("Enter Field you need to change:");
                     String field1 = Main.sc.nextLine();
                     System.out.println("Enter new data:");
                     String input1 = Main.sc.nextLine();

                     Object value1;

                     if(field1.equalsIgnoreCase("age")){
                         value1 = Integer.parseInt(input1);
                     }else{
                         value1 = input1;
                     }
                     update(field1,value1);
                     break;
                 case 4:
                     exit = true;
                     filtered.clear();
                     break;
             }

         }
    }
}