package bank.service;
//on work

import java.util.Date;
import java.util.Optional;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantLock;

import javax.naming.AuthenticationException;
import javax.swing.text.html.Option;

import bank.exception.BankException;
import bank.exception.InsufficientFundsException;
import bank.exception.InvalidAmountException;
import bank.model.CurrentAccount;

public class TransferService {
    private CurrentAccount FromAcc;
    private AtomicBoolean flag = new AtomicBoolean(false);
    private Object lock = new Object();
    private AtomicBoolean failedRecieve = new AtomicBoolean(false);
    private AtomicBoolean failedSend = new AtomicBoolean(false);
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

    public Optional<Thread> SendMoney1(int Amount, long CustomerID) {
        if ((FromAcc.CustomerId() != CustomerID)) {
            return Optional.empty();
        }
        if (failedSend.get()) {
            return Optional.empty();
        }
        Thread sendMoney = new Thread(() -> {
            synchronized (lock) {
                while (flag.get()) {
                    try {
                        // Thread.currentThread().wait(); this will throw error as we hold locks lock
                        // not threads lock
                        lock.wait();
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }
                try {
                    Thread.sleep(3000);
                    FromAcc.withdraw(Amount);
                    flag.set(true);
                    lock.notifyAll();
                } catch (InvalidAmountException | InterruptedException | InsufficientFundsException | BankException e) {
                    e.printStackTrace();
                    failedSend.set(true);
                    failedRecieve.set(true);
                }
            }
        });
        return Optional.ofNullable(sendMoney);
    }

    // The rule is that the object you synchronize on must be the same object you
    // call wait() and notifyAll()

    public Optional<Thread> RecieveMoney1(int Amount, long CustomerID) {
        if ((ToAcc.CustomerId() != CustomerID)) {
            return Optional.empty();
        }
        if (failedRecieve.get() || failedSend.get()) {
            return Optional.empty();
        }
        Thread recieveMoney = new Thread(() -> {
            synchronized (lock) {
                while (!flag.get()) {
                    try {
                        lock.wait();
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }
                try {
                    Thread.sleep(3000);
                    ToAcc.deposit(Amount);
                    flag.set(false);
                    lock.notifyAll();
                } catch (InvalidAmountException | InterruptedException e) {
                    e.printStackTrace();

                }
            }
        });
        return Optional.ofNullable(recieveMoney);
    }

    public void interTransferCommunication(long CustomerID1, long CustomerID2, int Amount)
            throws AuthenticationException, InterruptedException {
        if (FromAcc.CustomerId() != CustomerID1 || ToAcc.CustomerId() != CustomerID2) {
            throw new AuthenticationException("Id of the Users didn't match..");
        }
        Optional<Thread> sendMoney = SendMoney1(Amount, CustomerID1);
        Optional<Thread> recieveMoney = RecieveMoney1(Amount, CustomerID2);
        if (sendMoney.get() == null) {
            throw new AuthenticationException("Id of the Users didn't match..");
        }
        if (recieveMoney.get() == null) {
            throw new AuthenticationException("Id of the Users didn't match..");
        }

        Thread sendMoneyThread = sendMoney.get();
        Thread recieveMoeyThread = recieveMoney.get();

        sendMoneyThread.start();
        recieveMoeyThread.start();
        sendMoneyThread.join();
        recieveMoeyThread.join();

    }
}

// learn the other locks and executer service and finish the logic
