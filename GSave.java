
public class GSave{

    private BankAccount bankAccount;

    @Override
    public void setBankAccount(BankAccount bankAccount){
        this.bankAccount = bankAccount;
    }

    @Override
    public String showAccountType(){
        return bankAccount.showAccountType() = "Gsave";
    }

    @Override
    public double getInterestRate(){
        return 4.0;
    }

    @Override
    public double getBalance(){
        return 1000.0;
    }

    @Override
    public String showBenefits(){
        return ""
    }





}

