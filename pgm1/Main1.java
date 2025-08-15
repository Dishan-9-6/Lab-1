package pgm1;

public class Main1 {

	public static void main(String[] args) {
		Employee e1 = new Employee("hardik",90,40000);
		Employee e2 = new Employee("sanath",99,35000);
		
		System.out.println("initial Employee details");
		e1.display_details();
		e2.display_details();
		e1.increse_Salary(10);
		e2.increse_Salary(15);
		e1.display_details();
		e2.display_details();
	}
}
