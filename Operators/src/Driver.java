
public class Driver {
	public static void main(String[] args) {

		int userAge = Integer.parseInt(args[0]);

		int minAge = 18;
		int maxAge = 60;

		boolean result = (userAge > minAge) || (userAge < maxAge);
        System.out.println(result);
	}
}
