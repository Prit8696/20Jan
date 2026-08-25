package java_Package;

public class Static6 {
	
	String a;
	int b;
	static int c=5;
	
	public static void a() {
		
	System.out.println("Hello Static");
	}
	
	public static void main(String[] args) {
		Static6 s6 =new Static6();
		a(); // Hello Static
		
		s6.a = "Selenium";
		s6.b=5;
		c=5;
		
		System.out.println(s6.a);
		System.out.println(s6.b);
		System.out.println(c);
	}

}
