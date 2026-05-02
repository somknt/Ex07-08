package java3;

public class BadAndGoodDisplay {

	public static void main(String[] args) {
		String familyName = "Suzuki";
		String firstName = "Ichiro";
		String year = "1998";
		String city = "Tokyo";
		
		System.out.println("氏名：" + familyName + " " + firstName + "年月：" + year + "居住地：" + city);

		String good = String.format(
				"氏名：%s %s\n出年：%s年\n 居住地：%s",
				familyName, firstName, year, city);
		System.out.println(good);
	}

}
