public class BankAccount {

    final private String accountNumber;
    final private String name;
    private String address;
    private String phoneNumber;
    private double balance;

    public BankAccount(String accNum, String name, String address, String ph_num, double balance) throws IllegalArgumentException{

        if(balance < 500){
            throw new IllegalArgumentException("Please try again with minimum balance 500");
        }
        this.accountNumber = accNum;
        this.name = name;
        this.address = address;
        this.phoneNumber = ph_num;
        this.balance = balance;
    }
    public String getAccountNumber(){
        return accountNumber;
    }
    public String getName() {
        return name;
    }

    public String getAddress() {
        return address;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public double getBalance() {
        return balance;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public void deposit(double amount){
        if(amount > 0){
            balance = balance + amount;
            System.out.println("Deposited "+amount);
        }else{
            System.out.println("Invalid amount");
        }
    }

    public void withdraw(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be positive");
        }
        if (amount > balance - 500) {
            throw new IllegalArgumentException("Minimum balance of 500 must remain");
        }

        balance -= amount;
        System.out.println("Withdrawal successful");
    }
}