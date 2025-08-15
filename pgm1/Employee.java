package pgm1;

public class Employee {
	String EmpName;
	int EmpId;
	double EmpSalary;
	
	Employee( String EmpName,int EmpId,double EmpSalary)
	{ 
			this.EmpName=EmpName;
			this.EmpId=EmpId;
			this.EmpSalary=EmpSalary;			
	}
	void display_details()
	{
		System.out.println("Employee name:"+this.EmpName);
		System.out.println("Employee id:"+this.EmpId);
		System.out.println("Employee salary:"+this.EmpSalary);
	}
	void increse_Salary(double percentage)
	{
		double increment=(percentage*this.EmpSalary)/100;
		double incresed_Salary=this.EmpSalary+increment;
		System.out.println("the salary incresed is :"+incresed_Salary);
		this.EmpSalary=incresed_Salary; //updates the current salary//
	}
}
