package day4;

public class largestOf3Numbers {
	
	public static void main(String[] args) {
		
		int a=1000,b=200,c=40;
		
		if(a>b && a>c) {
			System.out.println("a is largest"+a);
		}
		else if(b>a && b>c) {
			System.out.println("b is largest"+b);
		}
		else {
			System.out.println("c is largest"+c);
		}
		
		
	}

}
