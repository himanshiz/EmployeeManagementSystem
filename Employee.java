package empInfo;
import java.util.*;
public class Employee{
int employeeID, salary;
String name;
public void getInfo(){
Scanner obj= new Scanner(System.in);
System.out.println("Enter employee id:");
employeeID=obj.nextInt();
System.out.println("Enter employee name:");
obj.nextLine();
name=obj.nextLine();
System.out.println("Enter salary:");
salary=obj.nextInt();
}
public void displayInfo(){
System.out.println("ID: " + employeeID + " | Name: " + name + " | Salary: " + salary);
}
public int getSalary() {
return salary;
}
}


