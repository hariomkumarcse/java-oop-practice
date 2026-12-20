class Address
{
	String city;
	String state;

	Address(String city, String state)
	{
		this.city = city;
		this.state = state;
	}
}

class Person
{
	String name;
	Address address;

	Person(String name, Address address)
	{
		this.name = name;
		this.address = address;
	}

	void display()
	{
		System.out.println(name + " lives in " + address.city+ ", " + address.state);
	}
}

class MultipleClassesInOneFileDemo
{
	public static void main(String[] args)
	{
		Address a = new Address("Meerut", "Uttar Pradesh");
		Person p = new Person("Hariom", a);
		p.display();
	}
}