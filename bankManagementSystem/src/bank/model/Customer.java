package bank.model;

import java.util.Objects;

public record Customer(String name, long CustomerId, int age,String Id) {

    public Customer {
        Objects.requireNonNull(name, () -> "Cant be null");
        // Objects.requireNonNull(id,()-> "cant be null"); cant be null as primitive
        // long

        if (name.isBlank())
            throw new IllegalArgumentException("name must not be blank");
        if (CustomerId <= 0)
            throw new IllegalArgumentException("id must be positive");
    }
}