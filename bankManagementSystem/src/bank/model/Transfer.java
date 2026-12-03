package bank.model;

import java.time.Instant;
import java.util.Objects;

public record Transfer(long transferId, long fromAcc_CustomerId, long toAcc_CustomerId, Instant time, int Amount,
        TransactionType type, int balanceAfter) {
    public Transfer {
        if (transferId <= 0) {
            throw new IllegalArgumentException("Id cant be 0 or negetive");
        }
        Objects.requireNonNull(type);
        if (Amount <= 0) {
            throw new IllegalArgumentException("Amount cant be 0 or negetive");
        }
    }
}