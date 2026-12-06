package bank;

import java.io.BufferedWriter;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.util.List;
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
            int choice = sc.nextInt();
            Path paths = Paths.get("src/bank/security/CheckingFlag.txt");
            System.out.print("Enter your CustomerId : ");
            long customerId = sc.nextLong();
            boolean flag;
            boolean Accounts;
            try (BufferedWriter write = Files.newBufferedWriter(paths)) {
                switch (choice) {
                    case 1: {
                        boolean flag1 = false;
                        try (BufferedWriter writer = Files.newBufferedWriter(paths, StandardOpenOption.CREATE,
                                StandardOpenOption.APPEND)) {
                            List<String> lines = Files.readAllLines(paths);
                            if (lines.size() == 0) {
                                flag1 = true;
                            }
                            if (flag1) {
                                for (String str : lines) {
                                    String[] str1 = str.split(" , ");
                                    if ((str1[0].equals(String.valueOf(customerId))
                                            && (str1[1].equals(String.valueOf(true))))) {
                                        System.out.println("Account already signed Up");
                                        return;
                                    }
                                }
                            }
                            flag = false;
                            secure security = new secure(flag);
                            System.out.println("<<<<>>>>-Sign-Up-<<<<>>>>");
                            System.out.print("Enter your UserName : ");
                            String UserName = sc.next();
                            System.out.print("Enter your Password : ");
                            String Password = sc.next();
                            System.out.print("Enter your Confirmed Password : ");
                            String ConfirmedPassword = sc.next();
                            security.SignUp(UserName, ConfirmedPassword, Password);
                            flag = security.getFlag();
                            Accounts = security.getFlag();
                            String s = String.valueOf(customerId) + " , " + String.valueOf(flag) + " , "
                                    + String.valueOf(Accounts);
                            writer.write(s);
                            writer.newLine();
                            System.out.println("Thanks for Signing Up");
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                        break;
                    }
                    case 2:{
                        
                        break;
                    }
                    default:
                        break;
                }
            }
        } catch (Exception e) {
        }
    }
}
