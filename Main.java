package project2458345;

import java.util.LinkedList;
import javax.swing.JFrame;

public class Main {
    public static void main(String[] args) {
    	
    	Account account1 = new Account("Jeffery", "Ting",1, 2000);
		Account account2 = new Account("Hiran", "Patel",2, 1000);
		
		//Verifying my code on Part 1 
		System.out.println(account1.getBalance());
		System.out.println(account2.getBalance());
		
		account1.deposit(250);
		System.out.println(account1.getBalance());
		
		account2.withdraw(500);
		System.out.println(account2.getBalance());
		
			// trying another function
		Transaction j = new Transaction();
		j.transfer(account1, account2, 500);
		System.out.println(account1.getBalance());
		System.out.println(account2.getBalance());
      
		// Part two : Reading through CSV files
		
        LinkedList<Account> accounts = new LinkedList<>();
        
        
        LinkedList<String> firstNameList;
        LinkedList<String> secondNameList;
        LinkedList<Integer> accountNumList;
        LinkedList<Integer> accountBalanceList;
        
        String file = "C:\\Users\\2458345\\OneDrive\\project2458345\\src\\project2458345\\Accounts.csv"; 
        ReadAccounts readAccounts = new ReadAccounts(file);

   
         firstNameList = readAccounts.getFirstNames();
         secondNameList =  readAccounts.getSecondNames();
          accountNumList = readAccounts.getBankAccounts();
        accountBalanceList = readAccounts.getBankBalances();
        
       
      
       for (int i = 0; i < firstNameList.size(); i++) {
        	
            accounts.add ( new Account( firstNameList.get(i), secondNameList.get(i), accountNumList.get(i), accountBalanceList.get(i)));
                }

       //i create a new transaction object from transaction Class using its constructor.
   
       Transaction t = new Transaction();
       
       t.transfer(accounts.get(0), accounts.get(1), 500);
       System.out.println(accounts.get(0).getBalance());
       System.out.println(accounts.get(1).getBalance());
       
        
        // Deposit into the accounts(to evaluate my code functionality)
        accounts.get(4).deposit(500);
        System.out.println(accounts.get(4).getBalance());
        
     // grabbing from  each accounts
        System.out.println(accounts.get(3).getBalance());
        System.out.println(accounts.get(2).getBalance());
        
      
        //my testing for part 3
        GUI gui = new GUI(accounts);
        gui.setSize(600,600);  
        gui.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);  
        gui.setVisible(true);  
        
    //The reflection of the balance when you check the banking system is because I tested my code in Part 2, so it was reflected in the CSV file
    }
         
}