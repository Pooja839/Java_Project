package HW;

public class PalimdromeNumber {

	public static void main(String[] args) {
		
		int num =121;
		int org_num=num;
		int rev=0;
		
		while(num!=0) {
			rev=rev*10+num%10;
			num=num/10;
			
		}
		System.out.println(rev);
		
		if(org_num==rev) {
			System.out.println("Given number is a palimdrome number "+org_num);
		}
		else {
			System.out.println("Not palimdrome number "+org_num);
		}
		
		
		
		

	}

}
