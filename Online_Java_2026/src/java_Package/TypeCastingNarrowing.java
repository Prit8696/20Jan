package java_Package;

public class TypeCastingNarrowing {

	public static void main(String[] args) {

		// double to int conversion
		double b = 5.0;
		int a = (int) b;
		System.out.println(a); // manual casting
		System.out.println(b);

		// String to int conversion
		String s = "10";
		int i = Integer.parseInt(s);
		System.out.println(i);

		// int to string conversion
		int z = 7;
		String t = String.valueOf(z);
		System.out.println(t.length());
		System.out.println(t);

	}

}
