package day6;
/*
 1)Declare an array
 2)add values in it
 3)find size of an array
 4)read single value from an array
 5)read multiple values from an array
 
 */

public class SingleDimensinalArray {

	public static void main(String[] args) {
		//declaring array
		//approach1
		/*
		int a[]=new int[5];
		a[0]=100;
		a[1]=200;                         //we are using this approach for the fix number data we have to store
		a[2]=300;
		a[3]=400;
		a[04]=500;
		*/
		
		//Apprach2
		
		int a[]= {100,200,300,400,500};
		
		//find length of an array
		System.out.println("length of array : "+a.length);
		
		//read single value from array
		System.out.println("value of single array is "+a[3]);
		
		//reading all values from array
		
		for(int i=0;i<a.length;i++) {
			System.out.println(a[i]);
		}
		
		
		
		
	}

}
