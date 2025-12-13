
public class GSave implements BankAccountDecorator {

    private BankAccount bankAccount;

    public GSave(BankAccount bankAccount) {
        this.bankAccount = bankAccount;
    }

    @Override
    public void setBankAccount(BankAccount bankAccount) {
        this.bankAccount = bankAccount;
    }

    @Override
    public String showAccountType() {
        return bankAccount.showAccountType() + "Gsave";
    }

    @Override
    public double getInterestRate() {
        return bankAccount.getInterestRate() + 2.5;
    }

    @Override
    public double getBalance() {
        return bankAccount.getBalance() + 10000.0;
    }

    @Override
    public String showBenefits() {
        return bankAccount.showBenefits() + "Standard Savings Account, Gcash Transfer";

    }

    @Override
    public double computeBalanceWithInterest() {
        return bankAccount.getBalance() + (bankAccount.getBalance() * (getInterestRate() / 100));
    }

    @Override
    public String showInfo() {
        return bankAccount.showInfo();
    }
}
