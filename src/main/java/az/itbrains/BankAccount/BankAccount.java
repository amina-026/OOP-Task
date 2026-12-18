package az.itbrains;

public class BankAccount {
    String owner;
    String accountNumber;
    double balance;

    BankAccount(String owner,String accountNumber,double balance){
        this.owner=owner;
        this.accountNumber=accountNumber;
        this.balance=balance;
    }
    void deposit(double amount){
        balance+=amount;
        System.out.println("cari hesaba "+amount+" elave olundu");
    }
    void showBalance(){
        System.out.println("cari balans "+balance);

    }
}
