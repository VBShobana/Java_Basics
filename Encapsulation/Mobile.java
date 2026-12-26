class Main{
    public static void main(String[] args){
        Mobile mob = new Mobile();
        mob.setPrice(75000);
        mob.setPrice(150000);
        System.out.println(mob.getPrice());
    }
}



class Mobile{
    private int price=50000;
   public void setPrice(int price) {
       this.price=price;
   }
   public int getPrice(){
       return price;
   } 
}
