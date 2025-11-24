package day3;

public class TernaryOperator {

	public static void main(String[] args) {
		
		//var = exp ? result1: result2;
		int a=200 ,b=100;
		
		//int x =(a>b)?a:b;
		int x =(a<b)?a:b;
		
		System.out.println(x);
		
		
		//Ex 2
		
		int y =(1==1)?100:200;
		System.out.println(y);
		
		//Ex 3 
		int person_age=30;      // find the person is eligible for vote or not
		String res=(person_age >=18)? "Eligible": "NotEligible";
		System.out.println(res);
		
		
		

	}

}
