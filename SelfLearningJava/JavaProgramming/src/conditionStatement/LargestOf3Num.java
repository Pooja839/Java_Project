package conditionStatement;

/*
 *  a>b and a>c     --- a is largest
 *  b>a and b>c     --- b is largest
 *  c>a and c>b    -----c is largest
 */
public class LargestOf3Num {

	public static void main(String[] args) {

		int a=100, b=50, c=30;
		
		if(a>b && a>c) {
			System.out.println("a is a largest number" +a);
		}else if(b>a && b>c) {
			System.out.println("b is a largest number " +b);
		}
		else {
			System.out.println("c is a largest number" +c);
		}
		
		
	}

}
