package declaring_arrays;
import java.util.Scanner;
public class Declaring_arrays {

    public static void main(String[] args) {
        Scanner scanner = new Scanner (System.in);
        
        do{
        System.out.print("\nEnter your bank account balance ($): ");
        double  acc = scanner.nextDouble();
        double original_acc = acc;                                      //setting up different variables to hold the values of the original account so that they will be updated individually
        double daily_acc = original_acc;
        double monthly_acc = original_acc;
        double annual_acc = original_acc;
        
        System.out.print("Enter the interest rate (%): ");
        double rate = scanner.nextDouble();
        double percentage_rate = rate / 100;                    //dividing the whole number to 100 so it will be converted to decimal
        
        if (acc > 0 && rate >0){
            //Daily Interest
            for (int i = 1; i <= 365; i++){
                double compound_Drate = (1 + percentage_rate/365);
               daily_acc *= compound_Drate; 
               
                if ( i == 365){
                    System.out.println("Your Balance of " + "$" + acc + " after daily interest of " + rate + "% is " + daily_acc);
                }
            }
            //Monthly Interest
            for (int i = 1; i <=12; i++){
                double compound_Mrate = (1 + percentage_rate / 12);
                monthly_acc *= compound_Mrate;
                
                if (i == 12){
                    System.out.println("Your Balance of " + "$" + acc + " after monthly interest of " + rate + "% is " + monthly_acc);
                }
            }
            //Annual Interest
            annual_acc *= (1 + percentage_rate);
            System.out.println("Your Balance of " + "$" + acc + "  after annual interest of " + rate + "% is " + annual_acc);
            
        }else {
            System.out.println("Cannot be Process.");
        }
            
            System.out.print("\nDo you want to do another transaction? (Y/N): ");
            scanner.nextLine();
            char option = scanner.nextLine().charAt(0);
            
 
            if (option == 'Y' || option == 'y'){
            } else if (option == 'N' || option == 'n') {
                break;
            } 
                
            
        }while (true);

    }
    
}
