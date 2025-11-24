package day5;

public class EvenOddNumber {

	public static void main(String[] args) {
		//print even numbers of 1 to 10
		
		//Approch 1
				/*int i=2;
				while(i<=10) {
					System.out.println(i);
					i+=2;
					
				}*/
		
		
		//Approch 2
			/*	int i=1;
				while(i<=10) {
					if(i%2==0) {
					System.out.println(i);
					}
					i++;
				}
			*/
		
		
		//Approch 3
	    int i=1;
		while(i<=10) {
			if(i%2==0) {
			System.out.println(i+ "Even");
			}
			else {
				System.out.println(i + "odd");
			}
			i++;
		}
		
		// print number in descending order
	//	int i =10;
	//	while(i>0) {
	//		System.out.println(i);
	//		i--;
	//	}
		
				

	}

}
