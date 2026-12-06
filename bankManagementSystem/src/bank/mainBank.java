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

        System.out.println("1 : Sign-up");// make sign up link with Account
        System.out.println("2 : Login ");
        System.out.println("3 : Forgot Password");
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Choice : ");
            int choice = sc.nextInt();
            Path paths = Paths.get("src/bank/security/CheckingFlag.txt");
            System.out.print("Enter your CustomerId : ");
            long customerId = sc.nextLong();
            boolean flag;
            boolean Accounts;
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
                case 2: {
                    boolean flag1 = false;
                    try (BufferedWriter writer = Files.newBufferedWriter(paths, StandardOpenOption.CREATE,
                            StandardOpenOption.APPEND)) {
                        List<String> lines = Files.readAllLines(paths);
                        if (lines.size() == 0) {
                            System.out.println("the user hasnt Signed up");
                            return;
                        }
                        for (String str : lines) {
                            String[] str1 = str.split(" , ");
                            if ((str1[0].equals(String.valueOf(customerId))
                                    && (str1[1].equals(String.valueOf(true))))) {
                                System.out.println("User is Already logged in");
                                flag = true;
                                return;
                            }
                        }
                        List<String> lines1 = Files.readAllLines(paths);
                        int idx = -1;

                        for (String string : lines1) {
                            String[] str = string.split(" , ");
                            if ((str[0].equals(String.valueOf(customerId)))
                                    && (str[1].equals(String.valueOf(false)))) {
                                idx = lines1.indexOf(string);
                                lines1.remove(idx);
                                break;
                            }
                        }
                        if (!flag1) {
                            flag = false;
                            System.out.println("<<<<>>>>-lOGIN-<<<<>>>>");
                            secure security = new secure(flag);
                            System.out.print("Enter your Username : ");
                            String Username = sc.next();
                            System.out.println("Enter Your Password : ");
                            String Password = sc.next();
                            security.login(Username, Password);
                            flag = security.getFlag();
                            Accounts = security.getFlag();
                            String newStr = String.valueOf(customerId) + " , " + String.valueOf(flag) + " , "
                                    + String.valueOf(Accounts);
                            if (idx == -1) {
                                System.err.println("Something went wrong");
                                flag = false;
                                Accounts = false;
                                return;
                            }
                            lines1.add(idx, newStr);
                            Files.write(paths, new byte[0]);
                            for (String string : lines1) {
                                writer.write(string);
                                writer.newLine();
                            }
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    break;
                }
                case 3: {
                    try (BufferedWriter writer = Files.newBufferedWriter(paths, StandardOpenOption.CREATE,
                            StandardOpenOption.APPEND)) {
                        List<String> lines = Files.readAllLines(paths);
                        if (lines.size() == 0) {
                            System.out.println("User need to sign up or login to use this service");
                            return;
                        }
                        for (String string : lines) {
                            String[] arr = string.split(" , ");
                            if ((arr[0].equals(String.valueOf(customerId)))
                                    && (arr[1].equals(String.valueOf(false)))) {
                                System.err.println("Signed Out");
                                return;
                            }
                        }
                        List<String> lines1 = Files.readAllLines(paths);
                        int idx = -1;

                        for (String string : lines1) {
                            String[] str = string.split(" , ");
                            if ((str[0].equals(String.valueOf(customerId)))
                                    && (str[1].equals(String.valueOf(true)))) {
                                idx = lines1.indexOf(string);
                                lines1.remove(idx);
                                break;
                            }
                            System.out.println("<<<<>>>>-Forgot-Password-<<<<>>>>");
                            flag = true;
                            secure security = new secure(flag);
                            System.out.println("Enter your Password :");
                            String Password = sc.next();
                            System.out.println("Enter your Username : ");
                            String Username = sc.next();
                            System.out.println("Enter your New Password : ");
                            String NewPassword = sc.next();
                            System.out.println("Confirm Your Password : ");
                            String Confirmed_Password = sc.next();
                            security.ForgotPassword(Username, Password, NewPassword, Confirmed_Password);
                            flag = security.getFlag();
                            Accounts = false;

                            String newstr = String.valueOf(customerId) + " , " + String.valueOf(flag) + " , "
                                    + String.valueOf(Accounts);
                            if (idx == -1) {
                                System.out.println("Some error has Occured");
                                flag = false;
                                Accounts = false;
                                return;
                            }
                            lines.add(idx, newstr);
                            Files.write(paths, new byte[0]);
                            for (String stringx : lines1) {
                                writer.write(stringx);
                                writer.newLine();
                            }
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    break;
                }
                default:
                    break;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
