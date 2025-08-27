package interest;

import java.util.Scanner;


public class Interest {

    
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        
        System.out.print("Enter principal amount: ");
        float amount = input.nextFloat();
        
        System.out.print("Enter annual interest rate (%):");
        int rate = input.nextInt();
        
        double iyear = (amount*rate*1)/100;
        
        System.out.println("Interest for one year: " +iyear);
        
       
 
    }
    
}
