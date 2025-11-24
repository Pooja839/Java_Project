package OOPs;

public class Student {
	
	
	//data : data members : Instance variable 
	int studentId;
	String studentName;
	String studentCity;
	
	
	//Constructor
	
	public Student() {
		System.out.println("creating object ");
	}
	
	
	public Student(int st) {
		System.out.println("Parameterized constructor: (int) ");
	}
	
	public Student(int i, String n, String c)
	{
		studentId = i;
		studentName = n;
		studentCity = c;
		
	}
	
	
	
	
	//Behaviour: member method : methods : (Functions)

	public void study(){
		
		System.out.println(studentName + " is studying");
		
	}
	
	public void showFullDetails() {
		System.out.println("My name is "+ studentName);
		System.out.println("My id is "+ studentId);
		System.out.println("My city is "+ studentCity);
	}
}
