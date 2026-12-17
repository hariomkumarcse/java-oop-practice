class Car
{
	String brand;
	String model;
	int speed;

	Car(String brand, String model)
	{
		this.brand = brand;
		this.model = model;
		this.speed = 0;
	}

	void accelerate(int amount)
	{
		speed = speed + amount;
	}

	void brake(int amount)
	{
		speed = speed - amount;
		if(speed < 0)
		{
			speed = 0;
		}
	}

	void display()
	{
		System.out.println(brand + " " + model + " is running at " + speed + " km/h ");
	}
}

public class ClassAnatomyDemo
{
	public static void main(String[] args)
	{
		Car c1 = new Car("Tata", "Nexon");
		c1.display();

		c1.accelerate(60);
		c1.display();

		c1.brake(80);
		c1.display();
	}
}