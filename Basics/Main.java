import java.util.Scanner;
class Main{
    //write program to find the largest number among 3 nos and get user from the user
    public static void main(String[] args) {
        System.out.println("Enter input for A :");

        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        System.out.println("Enter input for B :");
        int b = sc.nextInt();
        System.out.println("Enter input for C :");
        int c = sc.nextInt();

        if(a>=b && a>=c) {
            System.out.println("A is greater");
        }
        else if(b>=a && b>=c)
        {
            System.out.println("B is greater");
        }
    
    else{
            System.out.println("C is greater");
       } 
    }
}

    

        
        
        
    
    
    
    
    
    


    
        
