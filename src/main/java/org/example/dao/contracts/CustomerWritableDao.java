package org.example.dao.contracts;

import org.example.model.Customer;

public interface CustomerWritableDao {

    boolean add(Customer customer) throws Exception;

    boolean update(Customer customer) throws Exception;

    boolean delete(Customer customer) throws Exception;

}
