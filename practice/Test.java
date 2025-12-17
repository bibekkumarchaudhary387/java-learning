class Student{
	int roll;
	String name;
	int age;
	Student(int roll, String name, int age) {
		this.roll = roll;
		this.name = name;
		this.age = age;
	}
	void display () {
		System.out.println(roll+ " " +name+ " " +age);
	}
}
public class Test {
	public static void main (String[] args) {
		Student S1 = new Student (01, "Ramesh", 22);  
		Student S2 = new Student (02, "Hritik", 24);
		S1.display();
		S2.display();
	}
}