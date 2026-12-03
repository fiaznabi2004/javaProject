package bank.service;

import java.util.Date;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantLock;

import bank.exception.BankException;
import bank.exception.InsufficientFundsException;
import bank.exception.InvalidAmountException;
import bank.model.CurrentAccount;

public class TransferService {
    private CurrentAccount FromAcc;
    private CurrentAccount ToAcc;
    final ReentrantLock lock1 = new ReentrantLock();
    final ReentrantLock lock2 = new ReentrantLock();
    private Date date;

    public TransferService(CurrentAccount FromAcc, CurrentAccount ToAcc) {
        if (FromAcc == ToAcc) {
            throw new IllegalArgumentException("Cannot transfer to the same account");
        }
        this.FromAcc = FromAcc;
        this.ToAcc = ToAcc;
    }

    public void Recipt(long Amount) {
        System.out.println("<======> <RECIPT-TRANSFER> <======>");
        System.out.println("     From Account        :  " + FromAcc.CustomerId());
        System.out.println("     To Account          :  " + ToAcc.CustomerId());
        System.out.println("     Transferred Amount  :  " + Amount);
        System.out.println("     Date                :  " + this.date);
        System.out.println("<======> <=======-=======> <======>");
    }

    public void SendMoney(long amount) {
        date = new Date();
        AtomicBoolean withdrawOk = new AtomicBoolean(false);
        AtomicBoolean depositOk = new AtomicBoolean(false);
        CountDownLatch countLatcher1 = new CountDownLatch(1);
        Thread Acc1 = new Thread(() -> {
            try {
                try {
                    countLatcher1.await();
                    Thread.sleep(2000);
                    if (!withdrawOk.get()) {
                        return;
                    }
                } catch (InterruptedException e) {
                    System.out.println(e.getMessage());
                }
                ToAcc.deposit(amount);
                depositOk.set(true);
                System.out.println("Amount Recieved");
            } catch (InvalidAmountException e) {
                e.printStackTrace();
            }
        });
        Thread Acc2 = new Thread(() -> {
            try {
                try {
                    Thread.sleep(2000);
                } catch (InterruptedException e) {
                    System.out.println(e.getMessage());
                }
                FromAcc.withdraw(amount);
                withdrawOk.set(true);
                System.out.println("Amount Send");
            } catch (InvalidAmountException | InsufficientFundsException | BankException e) {
                e.printStackTrace();
            } finally {
                countLatcher1.countDown();
            }
        });
        Acc1.start();
        Acc2.start();
        try {
            Acc1.join();
            Acc2.join();
        } catch (InterruptedException e) {
            System.out.println(e.getMessage());
        }
        if (depositOk.get() && withdrawOk.get())
            Recipt(amount);
        else if (depositOk.get() || withdrawOk.get()) {
            System.out.println("refunding has failed");
        } else
            System.out.println("Money transfer fail");
    }

    /*
     * CountDownLatch withdrawDone = new CountDownLatch(1);
     * 
     * A latch is a gate that starts closed. Threads that call await() wait at the
     * gate until it opens. The 1 means the gate opens after countDown() is called
     * once.
     * 
     * java
     * withdrawDone.await(); // Acc1: wait here until the gate opens
     * withdrawDone.countDown(); // Acc2: open the gate (counter 1 -> 0)
     * 
     * Once the counter reaches 0, every waiting thread continues, and later await()
     * calls return immediately.
     * 
     * CountDownLatch latch = new CountDownLatch(2);
     * 
     * latch.countDown(); // counter 2 -> 1 (gate still closed)
     * latch.countDown(); // counter 1 -> 0 (gate opens)
     */

    public void DepositMoney1(int Amount, String Id, long customerID)
            throws InvalidAmountException, InsufficientFundsException, BankException {
        long Frombalance = FromAcc.currentBalance();
        long Tobalance = ToAcc.currentBalance();
        lock1.lock();
        try {
            FromAcc.withdraw(Amount);
            ToAcc.deposit(Amount);

        } catch (Exception e) {
            if (FromAcc.currentBalance() != Frombalance)
                FromAcc.deposit(Amount);
            if (ToAcc.currentBalance() != Tobalance) {
                ToAcc.withdraw(Amount);
            }
            System.out.println(e.getMessage());
        } finally {
            lock1.unlock();
        }
    }
}