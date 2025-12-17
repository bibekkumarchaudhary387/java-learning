class Marksheet {
	public static void main(String[] args) {
		int math = 85;
		int english = 90;
		int java = 75;
		int total = math + english + java;
		double percentage = (total/300.0)*100;
		System.out.println("Total Marks: " +total);
		System.out.println("percentage: " +percentage);
	}
}