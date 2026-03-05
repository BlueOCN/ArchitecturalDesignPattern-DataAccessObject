package org.example.validator;

import org.example.model.Customer;

public final class CustomerValidator {
    private CustomerValidator() {}

    public static void validate(Customer customer) {
        if (customer == null) {
            throw new IllegalArgumentException("Customer must not be null");
        }
        if (customer.getId() <= 0) {
            throw new IllegalArgumentException("Customer ID must be positive");
        }
        if (customer.getFirstName() == null || customer.getFirstName().isBlank()) {
            throw new IllegalArgumentException("Last name must not be empty");
        }
        if (customer.getLastName() == null || customer.getLastName().isBlank()) {
            throw new IllegalArgumentException("Last name must not be empty");
        }
    }
}
