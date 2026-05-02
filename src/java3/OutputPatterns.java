package java3;

public class OutputPatterns {

	public static void main(String[] args) {
		String familyName = "Suzuki";
		String firstName = "Ichiro";
		String year = "1998";
		String city = "Tokyo";
		
		System.out.println(String.format(
				"%s %sさんは%s年生生まれで、%sに住んでいます。",
				familyName,firstName, year, city));
		
		System.out.println(String.format(
				"氏名：%-12s\n年生： %-12s\n居住地：%-12s",
				familyName + " " + firstName, year + "年", city));

	}

}
