package Examples;
import java.util.Scanner;

public class Add2NumberUsingUserInput {

	public static void main(String[] args) {
		
		int x,y,sum;
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the two numbers");
		x=sc.nextInt();
		y=sc.nextInt();
		
		sum =x+y;
		
		System.out.println("The addition of x and y is "+sum);
		sc.close();
		

	}

}
