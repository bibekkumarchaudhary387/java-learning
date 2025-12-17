class OperatorsExample {
	public static void main(String[] args) {
		int a = 10;
	int b = a++; // b gets 10 (old value), then a becomes 11
	System.out.println(a); // 11
	System.out.println(b); // 10

	int x = 10;
	int y = ++x; // x becomes 11 first, then y gets 11
	System.out.println(x); // 11
	System.out.println(y); // 11
	}
}