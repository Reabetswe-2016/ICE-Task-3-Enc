/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package bankaccount;

/**
 *
 * @author Reabe
 */
public class BankAccount {
    private String accountNumber;
    private double balance;
    
    public void setAccountNumber(String accountNumber){
    this.accountNumber = accountNumber;
}
    public String getAccountNumber(){
        return accountNumber;
    }

    public double getBalance(){
        return balance;
    }
    public void setBalance(double balance){
        this.balance = balance;
 }
        
    public static void main(String[] arges){
        BankAccount acc = new BankAccount();
    
    acc.setAccountNumber("123456789");
    acc.setBalance(5000.50);
    
    System.out.println("Account Number: " + acc.getAccountNumber());
    System.out.println("Balance: " + acc.getBalance());
    }
}

