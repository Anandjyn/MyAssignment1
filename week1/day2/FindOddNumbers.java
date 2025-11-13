package week1.day2;

public class FindOddNumbers {

	public static void main(String[] args) {
		// Declare a variable maxRange with value 10
				int maxRange = 10;

				System.out.println("Odd numbers from 1 to " + maxRange + ":");

				// Use for loop to iterate from 1 to maxRange
				for (int i = 1; i <= maxRange; i++) {
					
					// Check if the number is odd using mod operator
					if (i % 2 == 1) {
						System.out.println(i);
					}
				}
			}
		}