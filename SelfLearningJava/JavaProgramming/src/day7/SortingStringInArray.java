package day7;

import java.util.Arrays;

public class SortingStringInArray {

	public static void main(String[] args) {
		
		String s[]= {"Pooja","Mahesh","Yah","Ganesh","Prachi","Rajkumar"};
		System.out.println("Before sorting");
		System.out.println(Arrays.toString(s));
		
		Arrays.sort(s);
		System.out.println("After sorting");
		System.out.println(Arrays.toString(s));
		
		

	}

}
