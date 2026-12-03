package bank.model;

import bank.exception.BankException;
import bank.exception.InsufficientFundsException;
import bank.exception.InvalidAmountException;

public sealed interface Account permits SavingsAccount,CurrentAccount {
    void deposit(long amount) throws InvalidAmountException;
    void  withdraw(long amount)throws InvalidAmountException, InsufficientFundsException, BankException;//we need to add throws here also as control is passed to here
    long CustomerId();
    int currentBalance();
    String Id();
    long previousWithdraw() throws BankException;
    long previousDeposit() throws BankException;
    void WithdrawalHistory();
    void DepositHistory();
}