class DefaultClass
{
	void show()
	{
		System.out.println("Default class: visible in same package only");
	}
}

final class FinalClass
{
	void show()
	{
		System.out.println("Final class: cannot be inherited");
	}
}

abstract class Shape
{
	abstract double area();

	void describe()
	{
		System.out.println("Area = " + area());
	}
}

class Circle extends Shape
{
	double radius;

	Circle(double radius)
	{
		this.radius = radius;
	}

	double area()
	{
		return Math.PI * radius * radius;
	}
}

class ClassModifiersDemo
{
	public static void main(String[] args)
	{
		new DefaultClass().show();
		new FinalClass().show();

		Shape s = new Circle(7);
		s.describe();
	}
}