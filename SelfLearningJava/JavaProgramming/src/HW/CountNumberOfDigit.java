package HW;

public class CountNumberOfDigit {

	public static void main(String[] args) {
		
		int num =122345898;
		int count=0;
		
		while(num>0) {
			num=num/10;
			count++;
			
		}
		System.out.println("Number of digits is : "+count);

	}

}
