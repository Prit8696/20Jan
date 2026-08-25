package java_Package;

public class Constructor2 {

	int id;
	String name;
	String address;

	Constructor2() {
		System.out.println("Hello Default constructor");
	}

	Constructor2(int a, String b, String c) {
		id = a;
		name = b;
		address = c;
	}

	public void displayinfo() {
		System.out.println(id + "  " + name + "  " + address);
	}

	public static void main(String[] args) {
		Constructor2 c2 = new Constructor2();

		Constructor2 c3 = new Constructor2(1, "John", "UK");
		c3.displayinfo();

	}

}
