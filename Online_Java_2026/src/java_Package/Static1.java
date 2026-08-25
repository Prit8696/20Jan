package java_Package;

public class Static1 {

	int x = 500;
	String s = "Hello";
	static int y = 100;

	// static method
	public static void method() {

		String x = "Hi";
		System.out.println(x);
	}
	
	public void method2() {
		int i =100;
		System.out.println(i);
	}

	public static void main(String[] args) {
		String y= "Hello";
		System.out.println(y);
		
		Static1 s1 =new Static1();
		s1.method2();
		method();
		
	}
}
