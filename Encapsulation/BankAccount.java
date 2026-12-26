class Main{
    public static void main(String[] args){
      BankAccount acct= new BankAccount();
        acct.setAccountBalance(10000);
        double finalbal=acct.getAccountBalance();
        System.out.println(finalbal);
        
    }
}

class BankAccount{
    private double balance=5000;
public void setAccountBalance(double balance){
    this.balance=balance;
}
public double getAccountBalance(){
    return balance;
}  
}
