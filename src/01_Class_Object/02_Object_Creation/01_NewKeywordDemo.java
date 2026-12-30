class Student
{
	int id;
	String name;

	Student()
	{
		System.out.println("Constructor called: object is being created");
	}

	void display()
	{
		System.out.println("Id: " + id + " , Name: " + name);
	}
}

class NewKeywordDemo
{
	public static void main(String[] args)
	{
		Student s1 = new Student();
		s1.id = 101;
		s1.name = "Hariom";
		s1.display();

		Student s2;
		s2 = new Student();
		s2.id = 102;
		s2.name = "Aman";
		s2.display();

		Student s3 = new Student();
		Student s4 = new Student();
		System.out.println("s3 == s4 ? " + (s3 == s4));

		s3.display();
	}
}