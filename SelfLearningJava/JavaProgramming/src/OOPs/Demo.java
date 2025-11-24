package OOPs;

public class Demo {

	public static void main(String[] args) {

		//now creating object of student
		
		Student st1;
		st1 = new Student();
		
		st1.studentName = "Pooja";
		st1.studentId = 2152600;
		st1.studentCity = "Nanded";
		
		st1.study();
		st1.showFullDetails();
		
		
		Student st2;
		st2 = new Student(741, "Rajkumar", "Pune");
		
		
		
		
		
		//st2.studentName = "Rajkumar";
		//st2.studentId = 2153600;
		//st2.studentCity = "Pune";
		
		st2.study();
		st2.showFullDetails();
	}

}
