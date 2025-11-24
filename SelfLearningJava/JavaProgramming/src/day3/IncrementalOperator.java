package day3;

public class IncrementalOperator {

	public static void main(String[] args) {
		
		//++ is called increment operator
		
		int a =10;
		System.out.println(a);
		
		a++;                //a=a+1;
		System.out.println(a);
		
		
		
		//post-increment
		int b =20;
		int res=b++;
		System.out.println(res);  //first assignment happend then increment
		System.out.println(b);
		
		
		
		//pre-increment
		int c =20;
		int res2=++c;
		System.out.println(res2);  //first it will increment the value then assignment
		System.out.println(c);
	
		
		

	}

}
