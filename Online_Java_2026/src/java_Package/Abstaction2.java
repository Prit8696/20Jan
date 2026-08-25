package java_Package;

public class Abstaction2 extends Abstaction1 {

	@Override
	public void eat() {
		System.out.println("Please eat");
	}

	public static void main(String[] args) {
		Abstaction2 ab2 = new Abstaction2();
		ab2.eat();
		ab2.a();

	}

}
