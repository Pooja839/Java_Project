package day3;

public class DecrementOperator {

	public static void main(String[] args) {
		
		int a=10;
		a--;
		System.out.println(a);//9
		
		
		//post decrement
		int b=100;
		int res=b--;
		System.out.println(res); //100
		System.out.println(b);  //99
		
		
		
		//pre decrement
		int c=100;
		int res2=--c;
		System.out.println(res2); //99
		System.out.println(c);  //99

	}

}
