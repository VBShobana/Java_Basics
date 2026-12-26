class Main{
  public static void main(String [] args){
    ATM atm = new ATM();
    atm.withdraw(3000);
    atm.withdraw(9000);
    double remainbal=atm.getBalance();
    System.out.println(remainbal);
  }
}
class ATM{
  private double balance = 10000;
    public void withdraw(double amount){
        if(amount>0 && amount <=balance){
            balance=balance-amount;
               System.out.println("Withdraw Succesfull");
        }
      else{
        System.out.println("Insufficient Balance");
      }
    
}
  public double getBalance(){
    return balance;
  }
}
