package week1.day2;

public class LearnOperator {

	public static void main(String[] args) {
		// Arithmatic Operator
		int b=7;
		int c=2;
		//addition (+)
		System.out.println(b+c);
		//Subraction
		System.out.println(b-c);
		//Multiplecation (*)
		System.out.println(b*c);
		//Division
		System.out.println(b/c);
		//Remainder
System.out.println("Remainder: " + (b % c));
		
		// Print only odd numbers from 1 to 9
		System.out.println("Odd numbers between 1 and 9:");
		for (int i = 1; i < 10; i++) {
			if (i % 2 != 0) {
				System.out.println(i);
			}
		}
	}
}

