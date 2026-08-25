package java_Package;

public class Static3 {

	int roll;
	String name;
	static String college = "IIT Bombay";

	// Constructor
	Static3(int r, String n) {
		roll = r;
		name = n;
	}

	public void getResult() {
		System.out.println(roll + "  " + name + "  " + college);
	}
	
	public static void main(String[] args) {
		

		Static3 s3 = new Static3(1, "John");
		Static3 s4 = new Static3(2, "Peter");
		Static3 s5 = new Static3(3, "Don");

		s3.getResult();
		s4.getResult();
		s5.getResult();
	}

}
