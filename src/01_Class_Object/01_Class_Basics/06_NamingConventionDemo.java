class BankAccount
{
	static final double MIN_BALANCE = 500.0;

	String accountHolderName;
	double currentBalance;

	void depositAmount(double amount)
	{
		currentBalance = currentBalance + amount;
	}

	boolean isBalanceLow()
	{
		return currentBalance < MIN_BALANCE;
	}

	void displayAccountDetails()
	{
		System.out.println(accountHolderName + " -> Rs." + currentBalance);
	}
}

class NamingConventionDemo
{
	public static void main(String[] args)
	{
		BankAccount hariomAccount = new BankAccount();
		hariomAccount.accountHolderName = "Hariom";
		hariomAccount.currentBalance = 300;

		hariomAccount.displayAccountDetails();
		System.out.println("Balance low? " + hariomAccount.isBalanceLow());

		hariomAccount.depositAmount(1000);
		hariomAccount.displayAccountDetails();
		System.out.println("Balance low? " + hariomAccount.isBalanceLow());
	}
}