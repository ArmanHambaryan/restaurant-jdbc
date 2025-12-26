package service;

import db.DBConnectionProvider;
import model.Customer;
import model.Order;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class CustomerService {


    private Connection connection = DBConnectionProvider.getInstance().getConnection();


    public void addCustomer(Customer customer) {
        String sql = "INSERT INTO customer (name,email,phone) VALUES (?,?,?)";
        try (PreparedStatement statement = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            statement.setString(1, customer.getCustomer_name());
            statement.setString(2, customer.getEmail());
            statement.setInt(3, Integer.parseInt(customer.getCustomer_phone()));
            statement.execute();


        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public List<Customer> allCustomers() {
        String sql = "SELECT * FROM customer";
        List<Customer> customers = new ArrayList<>();
        try (Statement statement = connection.createStatement()) {
            statement.executeQuery(sql);
            ResultSet resultSet = statement.getResultSet();
            while (resultSet.next()) {
                customers.add(getCustomerFromResultSet(resultSet));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return customers;
    }

    public List<Customer> printCustomerOrders(Customer customer) {
        String sql = "SELECT * FROM order WHERE customer_id = ?";
        List<Customer> customers = new ArrayList<>();
        try (Statement statement = connection.createStatement()) {
            statement.executeQuery(sql);
            ResultSet resultSet = statement.getResultSet();
            while (resultSet.next()) {
                customers.add(getCustomerFromResultSet(resultSet));

            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return customers;

    }


    private Customer getCustomerFromResultSet(ResultSet resultSet) throws SQLException {
        Customer customer = new Customer();
        customer.setId(resultSet.getInt("id"));
        customer.setCustomer_name(resultSet.getString("name"));
        customer.setCustomer_phone(resultSet.getString("phone"));
        customer.setEmail(resultSet.getString("email"));
        return customer;


    }

    private Order getOrderFromResultSet(ResultSet resultSet) throws SQLException {
        Order order = new Order();
        order.setId(resultSet.getInt("order_id"));
        order.setTotalPrice(resultSet.getDouble("total_price"));
        order.setStatus(resultSet.getString("status"));
        return order;


    }


}
