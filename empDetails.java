import java.util.*;
import empInfo.Employee;
public class empDetails{
public static void main (String[] args){
Scanner e= new Scanner(System.in);
System.out.println("Enter number of employees:");
int n = e.nextInt();
Employee[] empArray = new Employee[n];
for (int i = 0; i < n; i++) {
System.out.println("\nEmployee no. " + (i + 1) + ".....");
empArray[i] = new Employee(); 
empArray[i].getInfo();     
}
System.out.println("\n--- Stored Employee Details ---");
double totalSalary=0;
for (int i = 0; i < n; i++){
empArray[i].displayInfo();
totalSalary+=empArray[i].getSalary();
}
if (n > 0) {
double averageSalary=totalSalary / n;
System.out.println("\nAverage Salary: " + averageSalary);
}
else{
System.out.println("Invalid employee count !!");
}
}
}