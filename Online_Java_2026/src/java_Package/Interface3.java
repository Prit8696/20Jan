package java_Package;

public class Interface3 implements Interface2 {

	public void a() {
		System.out.println("a method");

	}

	public void b() {
		System.out.println("b method");

	}

	public static void main(String[] args) {

		Interface3 i3 = new Interface3();
		i3.a();
		i3.b();
	}

}
