package entities;

public class Bank {
    private int account;
    protected String holder;
    private double balance;


    public Bank(int account, String holder) {
        this.account = account;
        this.holder = holder;
        this.balance = 0.0;
    }

    // outro construtor criado para o teste
    public Bank() {
        this.balance = 0.0;
    }

    public int getAccount() {
        return account;
    }

    public double getBalance() {
        return balance;
    }

    public String getHolder() {
        return holder;
    }

    public void setHolder(String holder) {
        this.holder = holder;
    }

    public double deposit(double amount){
        this.balance += amount;
        return amount;
    }

    public double withdraw(double amount){
        double totalWithdraw = amount + 5.0; // Taxa de $5 do banco

        if(this.balance >= totalWithdraw){
            this.balance -= totalWithdraw;
        } else {
            System.out.println("Impossivel realizar o saque! Saldo insuficiente (taxa de $5).");
        }
        return totalWithdraw;
    }
}