class Main{
    public static void main(String[] args){
        AcctDetails bankBalance= new AcctDetails();
        bankBalance.setBalance(20000);
        System.out.println(bankBalance.getBalance());
        bankBalance.setBalance(-5000);
        System.out.println(bankBalance.getBalance());
    }
}
class AcctDetails{
    private double balance =10000;
    public void setBalance(double newBalance){
        if(newBalance>0){
             balance=newBalance;
        }
        else{
             System.out.println("Invalid Balance");
        }}
    
     public double getBalance(){
         return balance;
     }   
    }
