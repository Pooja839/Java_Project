package day3;

public class OperatorDemo {

	public static void main(String[] args) {
		
		//Arithematic Operators + - * / %
		
		int a =20,b=10;
		System.out.println("Sum of a and b is :"+(a+b));
		System.out.println("Diff of a and b is :"+(a-b));
		System.out.println("Multiplication of a and b is :"+(a*b));
		System.out.println("Division of a and b is :"+(a/b));
		System.out.println("Modulus of a and b is :"+(a%b));
		
		
		//Relational/Comparision Operators > >= <= != ==
		//Always returns boolean value-true/false
		
		System.out.println(a>b);
		System.out.println(a<b);
		System.out.println(a>=b);
		System.out.println(a<=b);
		
		b=20;
		System.out.println(a>=b);
		System.out.println(a<=b);
		
		System.out.println(a!=b);
		System.out.println(a==b);
		
		boolean res = a>b;
		System.out.println(res);
		
		
		//logical Operators && || !
		// returns boolean values - true/false
		//works between 2 boolean values
		
		boolean x =true;
		boolean y =false;
		
		System.out.println(x&&y); //false
		System.out.println(x||y);//true
		System.out.println(!x); //false
		System.out.println(!y); //true

		boolean b1 = 10>20;
		System.out.println(b1);   //false
		
		boolean b2 = 20>10;
		System.out.println(b2);   //tuue
		
		System.out.println(b1 && b2);
		System.out.println(b1 || b2);
		
		System.out.println((10<20)&& (20>10));
	}

}
