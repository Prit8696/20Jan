package java_Package;

public class Encapsulation1 {

	String name;
	int b;
	final int c = 2;

	public void a() {
		// c = 5;
	}

	final void d() {
		System.out.println("final method");
	}

	public void setName() {
		//this.name = s;
		this.b = 5;
		System.out.println(b);
		System.out.println(c);
	}

	public Object getName() {
		return name;

	}

}
