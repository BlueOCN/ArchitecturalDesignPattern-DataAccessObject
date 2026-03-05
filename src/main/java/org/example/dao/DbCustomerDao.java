package org.example.dao;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.dao.contracts.CustomerDao;
import org.example.dao.exceptions.CustomerDaoException;
import org.example.mapper.CustomerMapper;
import org.example.model.Customer;

import javax.sql.DataSource;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;

import static org.example.dao.queries.CustomerQueries.*;

@Slf4j
@RequiredArgsConstructor
public class DbCustomerDao implements CustomerDao {

    private final DataSource dataSource;

    @Override
    public Stream<Customer> getAll() throws Exception {
        List<Customer> customers = new ArrayList<>();
        try(Connection connection = dataSource.getConnection();
            Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery(GET_ALL_QUERY)
        ){
            while (resultSet.next()) {
                customers.add(CustomerMapper.mapRow(resultSet));
            }
        } catch (SQLException exception) {
            log.error("Error fetching all customers", exception);
            throw new CustomerDaoException("Failed to fetch all customers", exception);
        }
        return customers.stream();
    }

    @Override
    public Optional<Customer> getById(int id) throws Exception {
        try(Connection connection = dataSource.getConnection();
            PreparedStatement statement = connection.prepareStatement(GET_BY_ID_QUERY)
        ){
            statement.setInt(1, id);
            Optional<Customer> resultSet = getOptionalCustomer(statement);
            if (resultSet.isPresent()) return resultSet;
        } catch (SQLException exception) {
            log.error("Error fetching customer by ID: {}", id, exception);
            throw new CustomerDaoException("Failed to fetch customer", exception);
        }
        return Optional.empty();
    }

    private static Optional<Customer> getOptionalCustomer(PreparedStatement statement) {
        try (ResultSet resultSet = statement.executeQuery()) {
            if (resultSet.next()) {
                return Optional.of(CustomerMapper.mapRow(resultSet));
            }
        } catch (SQLException e) {
            log.error("Error executing query: {}", statement, e);
            throw new CustomerDaoException("Failed to execute query", e);
        }
        return Optional.empty();
    }

    @Override
    public boolean add(Customer customer) throws Exception {
        try(Connection connection = dataSource.getConnection();
            PreparedStatement statement = connection.prepareStatement(ADD_QUERY)
        ) {
            statement.setInt(1, customer.getId());
            statement.setString(2, customer.getFirstName());
            statement.setString(3, customer.getLastName());
            statement.executeUpdate();
            return true;
        } catch (SQLException exception) {
            log.error("Error adding customer with ID: {}", customer.getId(), exception);
            throw new CustomerDaoException("Failed to insert customer", exception);
        }
    }

    @Override
    public boolean update(Customer customer) throws Exception {
        try (Connection connection = dataSource.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(UPDATE_BY_ID_QUERY)
        ) {
            preparedStatement.setString(1, customer.getFirstName());
            preparedStatement.setString(2, customer.getLastName());
            preparedStatement.setInt(3, customer.getId());
            preparedStatement.executeUpdate();
            return true;
        } catch (SQLException exception) {
            log.error("Error updating customer with ID: {}", customer.getId(), exception);
            throw new CustomerDaoException("Failed to update customer", exception);
        }
    }

    @Override
    public boolean delete(Customer customer) throws Exception {
        try (Connection connection = dataSource.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(DELETE_BY_ID_QUERY)
        ){
            preparedStatement.setInt(1, customer.getId());
            preparedStatement.executeUpdate();
            return true;
        } catch (SQLException exception) {
            log.error("Error deleting customer with ID: {}", customer.getId(), exception);
            throw new CustomerDaoException("Failed to delete customer", exception);
        }
    }
}
