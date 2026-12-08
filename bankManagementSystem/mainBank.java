package bank;

import java.io.BufferedWriter;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Scanner;
import bank.model.AccountType;
import javax.security.auth.login.AccountNotFoundException;

import bank.exception.AuthenticationException;
import bank.exception.BankException;
import bank.exception.InsufficientFundsException;
import bank.exception.InvalidAmountException;
import bank.model.Account;
import bank.model.CurrentAccount;
import bank.model.Transaction;
import bank.model.TransactionType;
import bank.security.secure;
import bank.service.AccountService;
import bank.service.TransferService;
import bank.store.AccountRepo;
import bank.store.transactionRepo;
import bank.*;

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
            boolean flag = false;
            boolean Accounts = false;
            switch (choice) {
                case 1: {
                    boolean flag1 = false;
                    try (BufferedWriter writer = Files.newBufferedWriter(paths, StandardOpenOption.CREATE,
                            StandardOpenOption.APPEND)) {
                        List<String> lines = Files.readAllLines(paths);

                        for (String str : lines) {
                            String[] str1 = str.split(" , ");
                            if ((str1[0].equals(String.valueOf(customerId))
                                    && (str1[1].equals(String.valueOf(true))))) {
                                System.out.println("Account already signed Up");
                                flag1 = true;
                                break;
                            }
                        }
                        if (!flag1) {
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
                        }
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
                                flag1 = true;
                                break;
                            }
                        }
                        if (!flag1) {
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
                default: {
                    System.out.println("Invalid Option");
                    break;
                }
            }
            // Account creation part
            AccountService account = new AccountService();
            String id = " ";
            AccountType Tx = null;
            Map<Long, Transaction> transactionAcc = new HashMap<>();
            List<CurrentAccount> currAccount = new ArrayList<>();
            boolean accPresent = false;
            Path pathx = Paths.get("data", "accounts.csv");
            if (!Files.exists(pathx))
                Files.createFile(pathx);
            boolean AccountCreate = false, isAvailable = false;
            List<String> str = Files.readAllLines(paths);
            for (String string : str) {
                String[] x = string.split(" , ");
                if (x[0].equals(String.valueOf(customerId))) {
                    AccountCreate = Boolean.valueOf(x[2]);
                    isAvailable = Boolean.valueOf(x[1]);
                    break;
                }
            }
            System.out.println("Processing ... ");
            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            boolean flagx = false;
            List<String> lines = Files.readAllLines(pathx);
            if (lines.size() == 0) {
                flagx = true;
            }
            if (!flagx) {
                for (String string : lines) {
                    String[] arr = string.split(" , ");
                    CurrentAccount currAcc = new CurrentAccount(Long.valueOf(arr[1]), arr[2]);
                    currAccount.add(currAcc);
                }
            }
            AccountRepo repoCreate = new AccountRepo(currAccount);
            transactionRepo transactionRepos = new transactionRepo(transactionAcc);
            if (isAvailable == true && AccountCreate == true) {
                System.out.println("checking if the account is created or not .... ");
                try {
                    Thread.sleep(2000);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                if (lines.size() != 0) {
                    for (String string : lines) {
                        String[] arr = string.split(" , ");
                        if ((arr[0].equals(String.valueOf(true)) && (arr[1].equals(String.valueOf(customerId))))) {
                            System.out.println("Account has been found ...");
                            accPresent = true;
                            try {
                                Thread.sleep(1000);
                            } catch (InterruptedException e) {
                                e.printStackTrace();
                            }
                            break;
                        }
                    }
                } else if (!accPresent) {
                    System.out.println("Create an Account : ");
                    System.out.print("Enter your Account Id : ");
                    try {
                        Thread.sleep(2000);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    String stringId = sc.next();
                    System.out.println("Enter your Account Type : ");
                    System.out.println("   Option 1 : Current");
                    System.out.println("Ongoing no Option 2 now ..");
                    System.out.print("Which One do you prefer (name only) : ");
                    String type = sc.next();
                    type = type.toUpperCase();
                    AccountType T = AccountType.valueOf(type);
                    Optional<Account> acc = account.createAccount(T, stringId, customerId);
                    if (!acc.isPresent()) {
                        System.out.println("Account creation Failed");
                        return;
                    }
                    Account acc1 = acc.get();
                    accPresent = true;
                    CurrentAccount currAcc = new CurrentAccount(customerId, stringId);
                    repoCreate.addCurrAcc(currAcc, accPresent);
                    id = stringId;
                    Tx = T;
                    try {
                        Thread.sleep(2000);
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                    repoCreate.writeAllFile(accPresent);
                }
            } else {
                System.out.println("Account creation problem");
                return;
            }
            if (Tx == null || id == " ") {
                System.err.println("Something went Wrong");
                return;
            }
            // Account services
            System.out.println("Getting all the services ready ------");
            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

            if (accPresent) {
                Optional<CurrentAccount> acc = repoCreate.giveCurrentAccount(customerId, id, flag);
                if (!acc.isPresent()) {
                    System.out.println("Account is not present ");
                    return;
                }
                CurrentAccount currentAccount1 = acc.get();
                System.out.println("Enter your Service : ");
                System.out.println("1 : WithDraw");
                System.out.println("2 : Deposit");
                System.out.println("3 : Current Balance");
                System.out.println("4 : History");
                System.out.println("5 : Send Money");
                int choice1 = sc.nextInt();
                switch (choice1) {
                    case 1: {
                        System.out.println(" ... Withdrawal Service ... ");
                        try {
                            Thread.sleep(1000);
                        } catch (InterruptedException e) {
                            e.printStackTrace();
                        }
                        System.out.println("Enter the Amount u want to Withdraw : ");

                        int Amount = sc.nextInt();
                        try {
                            Thread.sleep(1000);
                        } catch (InterruptedException e) {
                            e.printStackTrace();
                        }
                        System.out.println("Do you want to Proceed(Y/N): ");
                        String reply = sc.next();
                        if (reply.equalsIgnoreCase("y")) {
                            Optional<Transaction> withdrawService = account.WithDraw(currentAccount1, id, customerId,
                                    Amount);
                            if (!withdrawService.isPresent()) {
                                System.err.println("Withdraw failed...");
                                return;
                            }
                            Transaction transaction = withdrawService.get();
                            transactionRepos.addRecordTransaction(transaction);
                            transactionRepos.writeFile(transaction);
                        } else {
                            System.out.println("Action cancelled");
                            return;
                        }
                        try {
                            Thread.sleep(1000);
                        } catch (InterruptedException e) {
                            e.printStackTrace();
                        }
                        System.out.println("Withdrawing..");
                        try {
                            Thread.sleep(1000);
                        } catch (InterruptedException e) {
                            e.printStackTrace();
                        }
                        System.out.println("Withdrawal Done ... ");
                        break;
                    }
                    case 2: {
                        System.out.println("--- Depository Service ---");
                        try {
                            Thread.sleep(1000);
                        } catch (InterruptedException e) {
                            e.printStackTrace();
                        }
                        System.out.println("Enter the Amount u want to deposit : ");
                        int Amount = sc.nextInt();
                        try {
                            Thread.sleep(1000);
                        } catch (InterruptedException e) {
                            e.printStackTrace();
                        }
                        System.out.println("Do you want to proceed(Y/N) : ");
                        String reply = sc.next();
                        if (reply.equalsIgnoreCase("y")) {
                            Optional<Transaction> depositService = account.Deposit(currentAccount1, id, customerId,
                                    Amount);
                            if (!depositService.isPresent()) {
                                System.err.println("Service failed ");
                                return;
                            }
                            Transaction transaction = depositService.get();
                            transactionRepos.addRecordTransaction(transaction);
                            transactionRepos.writeFile(transaction);
                        } else {
                            System.out.println("Action Cancelled");
                            return;
                        }
                        try {
                            Thread.sleep(1000);
                        } catch (InterruptedException e) {
                            e.printStackTrace();
                        }
                        System.out.println("Depositing .... ");
                        try {
                            Thread.sleep(1000);
                        } catch (InterruptedException e) {
                            e.printStackTrace();
                        }
                        System.out.println("Amount Deposited");
                        break;
                    }
                    case 3: {
                        //will do 
                        break;
                    }
                    case 4: {
                        //will do
                        break;
                    }
                    case 5: {
                        //in ctg
                        break;
                    }
                    default: {
                        System.err.println("Invalid.");
                        return;
                    }
                }
            } else {
                System.out.println("Your Account is not present ...");
                return;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

// javac -d out $(find src -name "*.java")
// -d out put the output in out named folder
// $() -> runs the inside command and paste the output in outer command