package java_Package;

public class Static5 {
	
	int x =10;
	static int y =5;
	
	//non static method 
	public void a() {
		
	int z=10;
	System.out.println(z);
	}

	static int b=6;
	
	public static void b() {
		int a=5;
		System.out.println(a);
	}
	
	public static void main(String[] args) {
		Static5 s5 = new Static5();
		s5.a(); //10
		//b(); //5
		System.out.println(b);
		b();
		System.out.println(y);
		

	}

}
