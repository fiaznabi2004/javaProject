package bank.service;

import java.time.Instant;
import java.util.Optional;
import bank.exception.AccountNotFoundException;
import bank.exception.BankException;

import bank.exception.InsufficientFundsException;
import bank.exception.InvalidAmountException;
import bank.model.Account;
import bank.model.AccountType;

import bank.model.CurrentAccount;
import bank.model.SavingsAccount;
import bank.model.Transaction;
import bank.model.TransactionType;

public class AccountService {

    public Optional<Account> createAccount(AccountType T, String Id, Long customerId) {
        if (T == AccountType.SAVING) {
            SavingsAccount savingAcc = new SavingsAccount(Id, customerId);
            return Optional.ofNullable(savingAcc);
        } else if (T == AccountType.CURRENT) {
            CurrentAccount currentAcc = new CurrentAccount(customerId, Id);
            return Optional.ofNullable(currentAcc);
        } else
            return Optional.empty();
    }

    public Optional<Transaction> WithDraw(Account T, String Id, Long CustomerId, int Amount)
            throws AccountNotFoundException, InvalidAmountException, InsufficientFundsException, BankException {
        synchronized (this) {
            if (!(T.Id().equals(Id)) || !(T.CustomerId() == CustomerId)) {// primitive long does the usual == as they
                                                                          // are
                // primitive unlike string
                // if we used Long = new Long .. then we could use
                // equals(already overridden)
                throw new AccountNotFoundException("No Account Found");
            }
            T.withdraw(Amount);
            Transaction transaction = new Transaction(CustomerId, Id, Amount, T.currentBalance(), Instant.now(),
                    TransactionType.WITHDRAWAL);
            return Optional.ofNullable(transaction);
        }
    }// Instant x = Instant.now();

    public Optional<Transaction> Deposit(Account T, String Id, long CustomerId, int Amount)
            throws AccountNotFoundException, InvalidAmountException {
        synchronized (this) {
            if (!(T.Id().equals(Id)) || !(T.CustomerId() == CustomerId)) {
                throw new AccountNotFoundException("No account Found");
            }
            T.deposit(Amount);
            Transaction transaction = new Transaction(CustomerId, Id, Amount, T.currentBalance(), Instant.now(),
                    TransactionType.DEPOSIT);
            return Optional.ofNullable(transaction);
        }
    }

    public Optional<Integer> CurrentBalance(Account T, String Id, long CustomerId) throws AccountNotFoundException {
        if (!(T.Id().equals(Id)) || !(T.CustomerId() == CustomerId)) {
            throw new AccountNotFoundException("No account Found");
        }
        return Optional.ofNullable(T.currentBalance());
    }

    public void History(Account T, String Id, long CustomerId) throws AccountNotFoundException {
        if (!(T.Id().equals(Id)) || !(T.CustomerId() == CustomerId)) {
            throw new AccountNotFoundException("No account Found");
        }
        System.out.println("DepositHistory : ");
        T.DepositHistory();
        System.out.println();
        System.out.println("WithdrawHistory : ");
        T.WithdrawalHistory();
    }
}