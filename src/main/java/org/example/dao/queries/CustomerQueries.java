package org.example.dao.queries;

public final class CustomerQueries {

    private CustomerQueries() {
    }

    public static final String GET_ALL_QUERY = "SELECT * FROM customers";
    public static final String GET_BY_ID_QUERY = "SELECT * FROM customers WHERE id = ?";
    public static final String ADD_QUERY = "INSERT INTO customers (id, first_name, last_name) VALUES(?, ?, ?)";
    public static final String UPDATE_BY_ID_QUERY = "UPDATE customers SET first_name = ?, last_name = ? WHERE id = ?";
    public static final String DELETE_BY_ID_QUERY = "DELETE FROM customers WHERE id = ?";
}
