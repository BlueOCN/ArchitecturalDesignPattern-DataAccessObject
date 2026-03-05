package org.example.mapper;

import org.example.model.Customer;

import java.sql.ResultSet;
import java.sql.SQLException;

public class CustomerMapper {

    private CustomerMapper() {}

    public static Customer mapRow(ResultSet resultSet) throws SQLException {
        return new Customer(
                resultSet.getInt("id"),
                resultSet.getString("first_name"),
                resultSet.getString("last_name")
        );
    }
}
