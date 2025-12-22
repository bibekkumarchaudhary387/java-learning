import java.util.Scanner;

class Calculator {
	public static void main(String[] args) {
		Scanner sc = new Scanner (System.in);

		System.out.println("----SIMPLE CALCULATOR----");
		System.out.println("'1' for Additon");
		System.out.println("'2' for Subtraction");
		System.out.println("'3' for Multiplication");
		System.out.println("Enter Your Choice (1-3): ");

		int choice = sc.nextInt();
		int a = 10;
		int b = 20;

		switch(choice) {
		case 1:
			System.out.println("Sum is: " +(a+b));
			break;
		case 2:
			System.out.println("Difference is: " +(a-b));
			break;
		case 3:
			System.out.println("Product is: " +(a*b));
			break;
		default:
			System.out.println("Invalid Inputs");
		}

	}
}