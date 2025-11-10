
package Day3;
import java.util.Scanner;
public class Day3 {
    static Scanner in = new Scanner(System.in);
   static double balance = 150.00;
      static  boolean isRunning = true;
       static int choice;
    public static void main(String[] args) {
        Day3 d3= new Day3();
        
        while(isRunning){
            System.out.println("===============");
        System.out.println("BANKING PROGRAM");
        System.out.println("===============");
        System.out.println("1. Show Balance");
        System.out.println("2. Deposit");
        System.out.println("3. Withdraw");
        System.out.println("4. Exit");
        System.out.println("===============");
        
        System.out.print("Enter Your Choice (1-4): ");
        choice = in.nextInt();
        
        switch(choice){
            case 1:
                d3.showBal(balance);
             break;
            case 2:
                balance += d3.deposit();
             break;
            case 3:
                balance -= d3.withdraw(balance);
             break;
            case 4: isRunning = false;
             break;
            default:
                System.out.println("INVALID CHOICE");
                    }
        }
        System.out.println("===============O~O==================");
        System.out.println("Thank you very much have a nice day!");
        System.out.println("===============O~O==================");
        
        in.close();
    }
public void showBal(double balance){
        System.out.println(balance);
    }
public double deposit(){
    double amount;
    System.out.print("Enter an amount to be deposited: ");
    amount = in.nextDouble();
    
    if(amount < 0 ){
        System.out.print("Amount  can't be  negative ");
        return 0;
    }
    else{
        return amount;
    }
}
public double withdraw(double balance){
    double amount;
    System.out.println("Enter amount to be  withdrawn: ");
    amount = in.nextDouble();
    if(amount > balance){
        System.out.println("INSUFFIENT FUNDS");
        return 0;
    }
    else if(amount < 0){
        System.out.println("Amount cant'be Negative");
        return 0;
    }
    else{
        return amount;
    }
}
}
