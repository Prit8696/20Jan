package java_Package;

public class Variable8 {

	int b = 10;
	static int c = 5;

	// static method
	public static void d() {
		int e = 15;
		System.out.println(e);
	}

	// non static method
	public void f() {
		int g = 5;
		System.out.println(g);
	}

	public static void main(String[] args) {
		int a = 6;
		System.out.println(a);  //6

		// static member calling
		System.out.println(c);   //5
		d();    //15

		// non static member calling
		Variable8 v8 = new Variable8();
		System.out.println(v8.b);   //10
		v8.f();  //5

	}

}
