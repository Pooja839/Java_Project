package day6;
/*
1)Declare an array
2)add values in it
3)find size of an array
4)read single value from an array
5)read multiple values from an array

*/



public class MultiDimentionalArray {

	public static void main(String[] args) {
		
		//1)Declare an array
		//approach1
		
		/*int a[][]=new int[3][2];
		
		a[0][0]=100;
		a[0][1]=200;
		
		a[1][0]=300;
		a[1][1]=400;
		
		a[2][0]=500;
		a[2][1]=600;
		*/
		
		//Approachh2
		int a[][]= {{100,200},{300,400},{500,600}};
		
		
		//find size of array
		System.out.println("length of row "+a.length);
		System.out.println("length of coloumn "+a[0].length);
		
		
		//read values of single array
		System.out.println("values of single array "+a[2][1]);
		
		//read value of multiple array
		for(int r=0;r<=2;r++) {
			for(int c=0;c<=1;c++) {
				System.out.println(a[r][c]);
			}
		}
		

	}

}
