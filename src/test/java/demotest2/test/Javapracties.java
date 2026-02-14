package demotest2.test;
// using referenc variable we create/instiatiase object varible
public class Javapracties {
	//instance variable
	String name;
	int rollno;
	
	//method
	void displayinfomation()
	{
	 System.out.println("Name:"+ name);
	 System.out.println("rollno:"+ rollno);
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Javapracties student1 = new Javapracties();
		Javapracties student2 = new Javapracties();
		
		// instiatize object/store data to the object student1
		student1.name = "omkar";
		student1.rollno = 202;
		student2.name ="ram";
		student2.rollno = 203;
		
		//display method
		student1.displayinfomation();
		student2.displayinfomation();
		
	}

}
