package java_Package;

public class Array1 {

	public static void main(String[] args) {

		int a[] = new int[5];

		System.out.println(a.length);

		// print default value of an integer array
		for (int i = 0; i < a.length; i++) {
			System.out.println(i);
		}

		a[0] = 5;
		a[1] = 10;
		a[2] = 15;
		a[3] = 20;
		a[4] = 25;

		System.out.println(a[3]);

	}

}
