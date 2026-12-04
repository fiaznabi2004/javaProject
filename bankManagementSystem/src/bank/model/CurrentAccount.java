package bank.model;


import java.util.ArrayList;
import java.util.Objects;
import java.util.Scanner;

import bank.exception.*;

public final class CurrentAccount implements Account { // as we dont want ot6hyer to create its subclass
    private int balance;
    private long prevBalanceW;
    private long prevBalanceD;
    private final String Id;
    private final long CustomerId;
    private ArrayList<Long> prevAmountWithdraw;
    private int depositcount = 1;
    private ArrayList<Long> prevAmountDeposit;
    private int withdrawcount = 1;
    private long floor = -1000;
    private long hard_floor = -1500;

    public int currentBalance() {
        return balance;
    }

    public CurrentAccount(long CustomerId,String Id) {
        this.CustomerId = Objects.requireNonNull(CustomerId, () -> "Cant be Null");
        this.Id = Objects.requireNonNull(Id, () -> "Cant be Null");
        this.balance = 0;
        this.prevAmountWithdraw = new ArrayList<>();
        this.prevAmountDeposit = new ArrayList<>();
    }

    @Override
    public synchronized void deposit(long amount) throws InvalidAmountException {
        if (amount <= 0) {
            throw new InvalidAmountException("Invalid Amount .. Try again");
        }
        this.prevBalanceD = amount;
        this.prevAmountDeposit.add(this.prevBalanceD);
        depositcount++;
        balance += amount;
    }

    @Override
    public synchronized void withdraw(long amount) throws InvalidAmountException, InsufficientFundsException, BankException {
        boolean flag = false;
        if (amount <= 0) {
            throw new InvalidAmountException("Invalid Amount");
        }
        if (this.balance - amount < this.floor) {
            flag = true;
            System.out.println("Going below limits. Are u Sure u want to go below:");
            String s = new Scanner(System.in).nextLine();
            if (s.equalsIgnoreCase("yes")) {
                long fee = amount / 2;
                long total = amount + fee;
                if (balance - total < this.hard_floor) {
                    throw new InsufficientFundsException("Insufficient funds");
                }
                this.prevBalanceW = total;
                this.prevAmountWithdraw.add(this.prevBalanceW);
                balance -= total;
                withdrawcount++;
                System.out.println("Extra 50% of the deposited money will be cut");
                return;
            } else {
                throw new BankException("Withdrawal declined");
            }
        }
        if (!flag) {
            prevBalanceW = amount;
            this.prevAmountWithdraw.add(this.prevBalanceW);
            withdrawcount++;
            balance -= amount;
        }
    }

    @Override
    public long CustomerId() {
        return this.CustomerId;
    }

    @Override
    public String Id() {
        return this.Id;
    }

    @Override
    public long previousDeposit() throws BankException {
        if (this.prevBalanceD == 0 && this.depositcount == 1) {
            throw new BankException("No history Present");
        }
        else
        return this.prevBalanceD;
    }

    @Override
    public long previousWithdraw() throws BankException {
        if (this.prevBalanceW == 0 && this.withdrawcount == 1) {
            throw new BankException("No history present");
        }
        else
        return this.prevBalanceW;
    }

    public void WithdrawalHistory() {
        prevAmountWithdraw.stream()
                .forEach(System.out::println);
    }

    public void DepositHistory() {
        prevAmountDeposit.stream()
                .forEach(System.out::println);
    }

    @Override
    public String toString() {
        return String.format("%d", this.CustomerId) + " " + Id;
    }
}

// stream and generics and optional