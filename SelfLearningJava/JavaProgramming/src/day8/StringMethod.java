package day8;

import java.util.Arrays;

public class StringMethod {

	public static void main(String[] args) {
		//String s ="welcome";
		//String s =new String("Welcome");
		//System.out.println(s);
		
		//length() - returns length of string
	    String s="welcome";
	    s.length();
	    System.out.println(s.length());
	    
	    //concat()	-joining strings
	    String s1 ="Welcome";
	    String s2 =" to java";
	    String s3 ="Automation";
	    
	    System.out.println(s1+s2);
	    System.out.println(s1.concat(s2));
	    System.out.println(s1+s2+s3);
	    System.out.println(s1.concat(s2).concat(s3));
	    
	    //trim() - remove spaces right and left side
	    s="   welcome   ";
	    System.out.println("Before Triming"+s.length());
	    System.out.println(s);
	    System.out.println(s.trim());
	    System.out.println("After triming"+s.trim().length());
	    
	    //charAt()	- returns a character from a string based on index 
	    s ="welcome";   //extract c 
	    System.out.println(s.charAt(3));
	    System.out.println(s.charAt(0));
	    
	    //contains() - returns true or false
	    System.out.println(s.contains("wel"));
	    System.out.println(s.contains("come"));
	    System.out.println(s.contains("WEL"));
	    System.out.println(s.contains("COME"));
	    
	    //equals(), equalsIgnoreCase()
	    s1 ="welcome";
	    s2 ="welcome";
	    
	    System.out.println(s1==s2);
	    System.out.println(s1.equals(s2));
	    System.out.println(s1.equals("Welcome"));
	    System.out.println(s1.equalsIgnoreCase("Welcome"));
	    
	    
	    //replace() -replace single/multiple (sequence) of characters in a string 
	    s = "welcome to selenium java selenuim python selenium c#";
	    System.out.println(s.replace('e', 'X'));
	    
	   System.out.println(s.replace("selenium", "Palywrite"));
	   
	   //substring() - extract substring from the main string
	   //Stating index - 0
	   //ending index - 1
	   s= "selnium";
	   System.out.println(s.substring(1, 5));
	   System.out.println(s.substring(0, 3));
	
	   //toUpperCase()  toLowerCase()
	   s = "welcome";
	   System.out.println(s.toUpperCase());
	   System.out.println(s.toLowerCase());
	   
	   //split() -split the string into multiple parts based on delimeter
	   s= "abc@gmail.com";
	   String a[]= s.split("@");
	   System.out.println(a[0]);  //abc
	   System.out.println(a[1]);  //@gamil.com
	   
	
	   // ex1 
	   String amount ="$15,20,35";   //exp 152035
	   
	   System.out.println(amount.replace("$",""));
	   
	   System.out.println(amount.replace("$", "").replace("",""));
	   
	   // ex2
	   s="abc,123@xyz";
	   
	   String arr1[]=s.split(",");
	   System.out.println(Arrays.toString(arr1));
	
	  String arr2[]= arr1[1].split("@");
	  System.out.println(Arrays.toString(arr2));
	  
	  System.out.println(arr1[0]);
	  
	}

}
