class LogicTest {
	public static void main(String[] args) {
		int a = 10;
		int b = 20;
		int largest = (a > b) ? a : b;
		System.out.println("Largest Value is " +largest);

		//swapping two values
		//before swapping
		System.out.println("The value of a is: " +a);
		System.out.println("The value of b is: " +b);

		a = a+b;
		b = a-b;
		a = a-b;
		System.out.println("The value of a is: " +a);
		System.out.println("The value of b is: " +b);
	}
}