

//transaction is a record of bank money movement

package bank.model;

import java.time.Instant;
import java.util.Objects;

/**
 * Transaction
 */
public record Transaction(long CustomerId, String id,int Amount,int balanceAfter,Instant timestamp,TransactionType type) {
public Transaction{
    Objects.requireNonNull(type);
     if(CustomerId<=0)
        throw new IllegalArgumentException("Id cant be 0 or negetive");
      if(Amount<=0)
        throw new IllegalArgumentException("need to add money");
    }
}