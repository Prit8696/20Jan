package java_Package;

public class IfElse4 {

	public static void main(String[] args) {
		int age = 25;
		int weight = 45;

		if (age > 18) {

			if (weight > 50) {
				System.out.println("Eligible");
			} else {
				System.out.println("Not eligible");
			}

		} else {
			System.out.println("Age is not grater than 18");
		}
	}

}
