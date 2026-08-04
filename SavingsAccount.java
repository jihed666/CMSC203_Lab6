/** A savings account, a type of BankAccount that earns interest and can have
    multiple sub-accounts under the same base account number. */
public class SavingsAccount extends BankAccount
{
	/** annual interest rate */
	private double rate = 0.025;

	/** identifies which savings account this is under the shared account number */
	private int savingsNumber = 0;

	/** hides the accountNumber inherited from BankAccount */
	private String accountNumber;

	/** standard constructor
	@param name the owner of the account
	@param amount the beginning balance */
	public SavingsAccount(String name, double amount)
	{
		super(name, amount);
		accountNumber = super.getAccountNumber() + "-" + savingsNumber;
	}

	/** calculates one month's worth of interest and deposits it into the account */
	public void postInterest()
	{
		double interest = getBalance() * rate / 12;
		deposit(interest);
	}

	/** overrides getAccountNumber to return this class's hidden accountNumber
	@return the account number of this savings account */
	public String getAccountNumber()
	{
		return accountNumber;
	}

	/** copy constructor - creates another savings account for the same owner
	@param oldAccount the savings account with information to copy
	@param amount the beginning balance of the new account */
	public SavingsAccount(SavingsAccount oldAccount, double amount)
	{
		super(oldAccount, amount);
		savingsNumber = oldAccount.savingsNumber + 1;
		accountNumber = super.getAccountNumber() + "-" + savingsNumber;
	}
}
