package lab_3;
import java.util.Scanner;

class Employee{
	private int id;
	private String name;
	private double salary;
	public Employee(int id, String name, double salary) {
		this.id=id;
		this.name=name;
		this.salary=salary;
	}
	
	public void display( ) {
		System.out.println("-----------------");
		System.out.println("Employee ID: "+id);
		System.out.println("Employee Name: "+name);
		System.out.println("Employee Salary:$"+salary);
	}
	
	public void raise_salary(double percent) {
		if(percent>0) {
			double increment=salary*percent/100;
			salary+=increment;
			System.out.println("salary increased by"+percent+"%($"+increment+")");
		}
		else {
			System.out.println("invalid percentage.salary not changeed");
		}
	}	
}
public class Employee_Demo {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("enter employee ID:");
		int id=sc.nextInt( );
		sc.nextLine( );
		System.out.print("enter employee name:");
		String name=sc.nextLine();
		System.out.print("enter employee salary:");
		double salary=sc.nextDouble();
		
		Employee emp=new Employee(id,name,salary);
		
		System.out.println("\n---Employee Details Before Salary Raise---");
		emp.display( );
		sc.close( );
		}

}
