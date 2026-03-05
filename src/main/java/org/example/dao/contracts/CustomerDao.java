package org.example.dao.contracts;

import org.example.model.Customer;

import java.util.Optional;
import java.util.stream.Stream;

public interface CustomerDao extends CustomerReadableDao, CustomerWritableDao {

    @Override
    Stream<Customer> getAll() throws Exception;

    @Override
    Optional<Customer> getById(int id) throws Exception;

    @Override
    boolean add(Customer customer) throws Exception;

    @Override
    boolean update(Customer customer) throws Exception;

    @Override
    boolean delete(Customer customer) throws Exception;
}
