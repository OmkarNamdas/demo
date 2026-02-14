package demotest2.test;

public class objusemethod {

	String name;
	int rollno;
	
	//method to inseert record
	
	void insertRecord(String studentname, int studentrollno)
	// it take 2 argument
	{
		name = studentname;
		rollno = studentrollno;
	}
			
	void displayInformation()
	{
		System.out.println("Name:" + name);
		System.out.println("roll:" + rollno);
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		objusemethod student1 = new objusemethod();
		objusemethod student2 = new objusemethod();
		
		//object initislize with using mthod
		student1.insertRecord("raj", 01);
		student2.insertRecord("tat", 19);
		
		// print information of student1 &2 
		student1.displayInformation();
		student2.displayInformation();
	}

}
