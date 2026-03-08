import java.util.*;

public class Employee{
    private int id;
    private String name;
    private int age;
    private String department;
    private String designation;
    private Employee manager;
    private List<Employee> subordinates = new ArrayList<>();

    public Employee(int id,String name,int age, String department,String designation){
        this.id = id;
        this.name = name;
        this.age = age;
        this.department = department;
        this.designation = designation;
    }
    public int getId() {
        return id;
    }
    public int getAge(){ return age; }
    public void setAge(int age){
        this.age = age;
    }
    public String getName() {
        return name;
    }
    public String getDesignation(){
        return designation;
    }
    public String getDepartment() {
        return department;
    }
    public List<Employee> getSubordinates(){
        return subordinates;
    }
    public void addSubordinate(Employee emp){
        subordinates.add(emp);
        emp.setManager(this);
    }
    public void removeSubordinate(Employee emp){
        subordinates.remove(emp);
        emp.setManager(null);
    }
    public Employee getManager(){
        return manager;
    }
    public void setManager(Employee manager){
        this.manager = manager;
    }

    public void updateDetails(String department, String designation) {
        this.department = department;
        this.designation = designation;
    }
    public void display() {
        System.out.println(
                name + " | " + age + " | " + designation + " | " + department +
                        " | Manager: " + (manager != null ? manager.getName() : "None"));
    }
}