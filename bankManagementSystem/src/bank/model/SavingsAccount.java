
package bank.model;

import java.util.ArrayList;
import java.util.Objects;

import bank.exception.BankException;
import bank.exception.InsufficientFundsException;
import bank.exception.InvalidAmountException;

public final class SavingsAccount implements Account {

    private int balance;
    private long prevBalanceW;
    private long prevBalanceD;
    private final String Id;
    private final long CustomerId;
    private ArrayList<Long> prevAmountWithdraw;
    private ArrayList<Long> prevAmountDeposit;
    private int withdrawcount = 1;
    private int depositcount = 1;
    private long floor = 500;

    @Override
    public int currentBalance() {
        return this.balance;
    }

    public SavingsAccount(String Id, long CustomerId) {
        this.CustomerId = Objects.requireNonNull(CustomerId, () -> "Cant be Null");
        this.Id = Objects.requireNonNull(Id, () -> "Cant be Null");
        this.balance = 500;
        this.prevAmountWithdraw = new ArrayList<>();
        this.prevAmountDeposit = new ArrayList<>();
    }

    // constructor works as initializer
    @Override
    public synchronized void deposit(long amount) throws InvalidAmountException {
        if (amount <= 0) {
            throw new InvalidAmountException("Invalid Amount");
        }
        this.prevBalanceD = amount;
        this.prevAmountDeposit.add(this.prevBalanceD);
        depositcount++;
        balance += amount;
    }

    @Override
    public synchronized void withdraw(long amount) throws InvalidAmountException, InsufficientFundsException {
        if (amount <= 0) {
            throw new InvalidAmountException("Invalid Amount");
        }

        if (this.balance - amount < this.floor) {
        throw new InsufficientFundsException("Insufficient Funds");
        }
        prevBalanceW = amount;
        this.prevAmountWithdraw.add(this.prevBalanceW);
        withdrawcount++;
        balance -= amount;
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
          throw new BankException("No history present");
        }
        return this.prevBalanceD;
    }

    @Override
    public long previousWithdraw() throws BankException {
        if (this.prevBalanceW == 0 && this.withdrawcount == 1) {
         throw new BankException("No history present");
        }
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
