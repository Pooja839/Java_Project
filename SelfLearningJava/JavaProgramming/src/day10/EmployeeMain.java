package day10;

public class EmployeeMain {

	public static void main(String[] args) {
		
		Employee emp1=new Employee();
		emp1.empid=101;
		emp1.job= "manager";
		emp1.name="Pooja";
		emp1.sal=50000;
		emp1.display();
		
		Employee emp2=new Employee();
		emp2.empid=102;
		emp2.job= "System Engineer";
		emp2.name="Rajkumar";
		emp2.sal=75000;
		emp2.display();
		

	}

}
