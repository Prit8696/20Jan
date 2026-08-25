package java_Package;

public class LogicalOperator1 {

	public static void main(String[] args) {

		int a = 10;
		int b = 5;
		int c = 15;

		// Logical ope - if 1 condition false , 2 will not check
		System.out.println(a < b && a < c);

		// Bitwise ope - if 1 will false, then 2 will also check
		System.out.println(a > b & a > c);

	}

}
