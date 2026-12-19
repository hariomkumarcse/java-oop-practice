class Mobile
{
	String company;
	int price;

	void show()
	{
		System.out.println(company + " mobile costs Rs. " + price);
	}
}

class ClassVsObjectDemo
{
	public static void main(String[] args)
	{
		Mobile m1 = new Mobile();
		m1.company = "Samsung";
		m1.price = 25000;

		Mobile m2 = new Mobile();
		m2.company = "Apple";
		m2.price = 80000;

		m1.show();
		m2.show();

		m1.price = 22000;
		m1.show();
		m2.show();

		System.out.println("m1 == m2 ? " + (m1 == m2));
	}
}