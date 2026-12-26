class Main{
  public static void main(String[] args){
    NewAccount acct = new NewAccount();
    acct.deposit(500);
    acct.withdraw(300);
    acct.checkBalance(1224);

  }
} 
  class NewAccount{
  private String acctHolderName;
  private double acctBalance = 1000;
  private int pin=1234;
  
  public void deposit(double amount){
    if(amount>0){
      acctBalance=acctBalance+amount;
      System.out.println("Successfull Deposit:" +acctBalance);
    }
    else{
         System.out.println(" Invalid Deposit");
    }
  }
  public void withdraw(double amount){
    if(amount>0 && amount<=acctBalance){
          acctBalance=acctBalance-amount;
      System.out.println("Successfull Withdraw:" +acctBalance);
    }
    else{
      System.out.println("Invalid withdraw");
    }
  }
  public void checkBalance(int enteredPin){
    if(enteredPin==pin){
      
      System.out.println("Pin Correct.The available balance is: " +acctBalance );
    }
    else{
      System.out.println("Invalid Pin. Rejected");
    }
  }  
  public double getUpdatedBalance(){
    return acctBalance;
  }
  }
  
  
