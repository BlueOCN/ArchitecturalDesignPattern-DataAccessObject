package org.example.dao;

import org.example.dao.contracts.CustomerDao;
import org.example.model.Customer;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Stream;

public class InMemoryCustomerDao implements CustomerDao {

    private final Map<Integer, Customer> idToCustomer = new HashMap<>();

    @Override
    public Stream<Customer> getAll() throws Exception {
        return idToCustomer.values().stream();
    }

    @Override
    public Optional<Customer> getById(int id) throws Exception {
        return Optional.ofNullable(idToCustomer.get(id));
    }

    @Override
    public boolean add(Customer customer) throws Exception {
        int id = customer.getId();
        Customer existing = idToCustomer.computeIfAbsent(id, k -> customer);
        return existing == customer;
    }

    @Override
    public boolean update(Customer customer) throws Exception {
        Customer replaced = idToCustomer.replace(customer.getId(), customer);
        return replaced != null;
    }

    @Override
    public boolean delete(Customer customer) throws Exception {
        int id = customer.getId();
        if (idToCustomer.containsKey(id)) {
            idToCustomer.remove(id);
            return true;
        }
        return false;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof InMemoryCustomerDao that)) return false;
        return Objects.equals(idToCustomer, that.idToCustomer);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(idToCustomer);
    }

    @Override
    public String toString() {
        final StringBuffer sb = new StringBuffer("InMemoryCustomerDao{");
        sb.append("idToCustomer=").append(idToCustomer);
        sb.append('}');
        return sb.toString();
    }
}
