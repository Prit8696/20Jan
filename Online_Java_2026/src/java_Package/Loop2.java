package java_Package;

import java.util.Arrays;

public class Loop2 {

	public static void main(String[] args) {
		
		// defining object array
		Object a[] = { "Selenium", 10.5, 3 > 12, 'C', 5 };

		System.out.println(Arrays.toString(a));
		// Print an array using for each loop
		for (Object b : a) {
			System.out.println(b);
		}

	}

}
