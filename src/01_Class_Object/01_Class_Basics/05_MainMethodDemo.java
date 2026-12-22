class MainMethodDemo
{
	public static void main(String[] args)
	{
		System.out.println("Program started.");
		System.out.println("Number of arguments: "+ args.length);

		for(int i = 0; i < args.length; i++)
		{
			System.out.println("args[" + i + "] = " + args[i]);
		}

		MainMethodDemo obj = new MainMethodDemo();
		obj.instanceMethod();

		staticMethod();
	}

	void instanceMethod()
	{
		System.out.println("Instance method called using object");
	}

	static void staticMethod()
	{
		System.out.println("Static method called directly");
	}
}