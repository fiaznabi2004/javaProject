
package bank.model;

/**
 * TransactionType
 */
public enum TransactionType {
    DEPOSIT("Deposit", true),
    WITHDRAWAL("Withdrawal", false),
    TRANSFER("Transfer", false);

    final String label;
    final Boolean credit;

    private TransactionType(String label, Boolean credit) {
        this.label = label;
        this.credit = credit;
    }

    public String getLabel() {
        return this.label;
    }

    public Boolean getCredit() {
        return this.credit;
    }

    @Override
    public String toString() {
        return this.label;
    }
}

// need to learn exception and Enum