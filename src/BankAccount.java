public class BankAccount {
    double balance = 0;
    double deposit;
    double draw;


    public BankAccount(double balance) {
        this.balance = balance;
    }

    void deposit(double amount){

        if(amount>=0){
            balance+=amount;
            System.out.println(amount+" added to balance succefully.");
        }else{
            System.out.println("the amount must be positive!!!");
        }

    }

    void withdraw(double draw){

        if(draw>=0 && draw<=balance){
            balance-=draw;
            System.out.println("withdraw done succefully.");
        }else{
            System.out.println("invalid input!!!");
        }
    }

    void displayBalance(){
        System.out.println("your current balance is "+balance+"DHs");
    }

    public static void main(String[] args) {
        BankAccount account1 = new BankAccount( 1000.0);

        account1.displayBalance();
        account1.deposit(500);
        account1.withdraw(600);
        account1.displayBalance();
    }
}
