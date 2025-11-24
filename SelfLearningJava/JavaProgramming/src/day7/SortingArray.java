package day7;

import java.lang.reflect.Array;
import java.util.Arrays;

public class SortingArray {

	public static void main(String[] args) {
		
		int a[]= {100,400,500,200,300,600};
		System.out.println("Before Sorting : ");
		System.out.println(Arrays.toString(a));
		
		
		Arrays.sort(a);
		System.out.println("After Sorting: ");
		System.out.println(Arrays.toString(a));
		

	}

}
