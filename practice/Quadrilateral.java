class Quadrilateral {
	Quadrilateral () {
		int l = 5;
		int b = 6;
		System.out.println("The area of rectangle is:" +(l*b));
	}
	Quadrilateral (int l) {
		int area = l*l;
		System.out.println("The area of square is: "+area);
	}
	Quadrilateral (int b, int h) {
		int ar = b*h;
		System.out.println("The area of Parellogram is: "+ar);
	}
	public static void main (String[] args) {
		Quadrilateral q1 = new Quadrilateral();
		Quadrilateral q2 = new Quadrilateral(7);
		Quadrilateral q3 = new Quadrilateral(5, 9);
		Quadrilateral q4 = new Quadrilateral (6);
	}
}