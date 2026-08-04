/** A checking account, a type of BankAccount that charges a fee per check cleared. */
public class CheckingAccount extends BankAccount
{
	/** the cost of clearing one check */
	public static final double FEE = 0.15;

	/** standard constructor
	@param name the owner of the account
	@param amount the beginning balance */
	public CheckingAccount(String name, double amount)
	{
		super(name, amount);
		setAccountNumber(getAccountNumber() + "-10");
	}

	/** overrides withdraw to add the check-clearing fee before withdrawing
	@param amount the amount to withdraw from the account
	@return true if there was sufficient funds to complete the transaction, false otherwise */
	public boolean withdraw(double amount)
	{
		return super.withdraw(amount + FEE);
	}
}
