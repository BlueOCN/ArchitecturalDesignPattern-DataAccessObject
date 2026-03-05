package org.example.dao.contracts;

import org.example.model.Customer;

import java.util.Optional;
import java.util.stream.Stream;

public interface CustomerReadableDao {

    Stream<Customer> getAll() throws Exception;

    Optional<Customer> getById(int id) throws Exception;

}
