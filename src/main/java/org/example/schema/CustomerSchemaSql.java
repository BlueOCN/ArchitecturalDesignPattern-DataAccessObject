package org.example.schema;

public class CustomerSchemaSql {
    public static final String CREATE_SCHEMA_SQL = "CREATE TABLE customers (id INT PRIMARY KEY, first_name VARCHAR(255), last_name VARCHAR(255))";
    public static final String DELETE_SCHEMA_SQL = "DROP TABLE customers";
}
