class Day2 {
	public static void main(String[] args) {
		int radius = 5;
		double pi = 3.14159;

		double area = pi * radius * radius;

		System.out.println("radius is: ", radius);
		System.out.println("Exact area is: ", area);

		int wholearea = (int) area;

		System.out.println("Approxed area is: ", wholearea);
	}
}