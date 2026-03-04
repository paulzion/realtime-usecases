package bankingSystem;

public class Main {
    public static void main(String[] args) {

        bankingSystem myAccount = new bankingSystem(1000.0);
        
        System.out.println("Starting Balance: $" + myAccount.getBalance());


        myAccount.deposit(500.0); 
        

        myAccount.withdraw(200.0); 
        
      
        myAccount.withdraw(2000.0); 
        

        System.out.println("Final Balance: $" + myAccount.getBalance());
    }
}