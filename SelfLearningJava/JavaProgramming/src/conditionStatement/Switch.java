package conditionStatement;

public class Switch {

	public static void main(String[] args) {

		String day ="MON";
		
		switch(day)
		{
		case"MON":
			System.out.println("It is monday");
		    break;
		case"TUES":
			System.out.println("It is tuesday");
            break;
		case"WENS":
		    System.out.println("It is Wendsnday");
		    break;
		default:
			System.out.println("Invalid day");
		}
	}

}
