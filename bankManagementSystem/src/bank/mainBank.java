package bank;

import java.util.Scanner;

import javax.security.auth.login.AccountNotFoundException;

import bank.exception.AuthenticationException;
import bank.exception.BankException;
import bank.exception.InsufficientFundsException;
import bank.exception.InvalidAmountException;
import bank.model.CurrentAccount;
import bank.security.secure;
import bank.service.AccountService;
import bank.service.TransferService;

public class mainBank {
    public static void main(String[] args) {
        System.out.println("<<<<<<<<<<>-Banking-System-<>>>>>>>>>>>");
        System.out.println("Enter the following Choices : ");

        System.out.println("1 : Login ");
        System.out.println("2 : Withdraw ");
        System.out.println("3 : Deposit ");
        System.out.println("4 : Withdrawal History ");
        System.out.println("5 : Deposit History ");
        System.out.println("6 : Forget Password ");
        System.out.println("7 : Sign-up");// make sign up link with Account

        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Choice : ");
            int count = 0;
            int choice = sc.nextInt();
            int z = count;
            TransferService transferService = null;
            AccountService accountService = null;
            CurrentAccount currentAcc = null;
            secure security = null;
            switch (choice) {
                case 1: {
                    security = new secure(z);
                    System.out.println("<<>>-<<>>-Login-<<>>-<<>>");
                    System.out.print("Enter your Username : ");
                    String UserName = sc.nextLine();
                    System.out.print("Enter your Password : ");
                    String Password = sc.nextLine();
                    try {
                        security.login(UserName, Password, z);
                    } catch (AuthenticationException | AccountNotFoundException e) {
                        System.out.println(e.getMessage());
                    } finally {
                        System.out.println("Thanks For Logging in ");
                    }
                    break;
                }
                case 2: {
                    System.out.println("<<<<<<>>>>>>-Withdraw-<<<<<<>>>>>>");
                    System.out.print("Enter the Amount : ");
                    long amount = sc.nextLong();
                    try {
                        currentAcc.withdraw(amount);
                    } catch (InvalidAmountException | InsufficientFundsException | BankException e) {
                        e.printStackTrace();
                    }
                    break;
                }
                case 3: {
                    System.out.println("<<<<<<<>>>>>>>-Deposit-<<<<<<<>>>>>>>");
                    System.out.print("Enter the Amount : ");
                    long amount = sc.nextLong();
                    try {
                        currentAcc.deposit(amount);
                    } catch (InvalidAmountException e) {
                        e.printStackTrace();
                    }
                    break;
                }
                case 4: {
                    System.out.println("<<<<<<>>>>>>-Withdraw-History-<<<<<<>>>>>>");
                    currentAcc.WithdrawalHistory();
                    break;
                }
                case 5: {
                    System.out.println("<<<<<<<>>>>>>>-Deposit-History-<<<<<<<>>>>>>>");
                    currentAcc.DepositHistory();
                    break;
                }
                case 6: {
                    System.out.println("<<<<<<<>-Forgot-Password-<>>>>>>>");
                    System.out.print("Enter your Old Password :");
                    String Pass = sc.nextLine();
                    System.out.print("Enter your New Password : ");
                    String NewPass = sc.nextLine();
                    System.out.println("Confirm your Password : ");
                    String Confirm_pass = sc.nextLine();
                    security = new secure(z);
                    try {
                        security.ForgotPassword(Pass, NewPass, Confirm_pass, z);
                    } catch (AuthenticationException e) {
                        e.printStackTrace();
                    }
                    break;
                }
                case 7: {
                    System.out.println("<<<<<<<<>-Sign-Up-<>>>>>>>>");
                    System.out.print("Enter Your Username : ");
                    String UserName = sc.nextLine();
                    System.out.print("Enter Your Password : ");
                    String Password = sc.nextLine();
                    System.out.print("Enter Your Confirmed Password : ");
                    String Confirmed_Password = sc.nextLine();
                    security = new secure(z);
                    try {
                        security.SignUp(UserName, Password, Confirmed_Password);
                    } catch (AuthenticationException e) {
                        e.printStackTrace();
                    }
                    String id = String.valueOf(z);
                    long customer_id = (long) (Math.floor(Math.random() * 1000 + Math.random()));
                    currentAcc = new CurrentAccount(customer_id,id);
                    break;
                }
                default:
                    break;
            }
        }
    }
}
