package java_Package;

public class Inheritance4 extends Inheritance3 {

	public void multiply(int x, int y) {
		z = x * y;
		System.out.println(z);
	}

	public static void main(String[] args) {

		int x = 20;
		int y = 10;

		Inheritance4 i4 = new Inheritance4();
		i4.add(20, 10);
		i4.substract(20, 15);
		i4.multiply(x, y);

	}

}
