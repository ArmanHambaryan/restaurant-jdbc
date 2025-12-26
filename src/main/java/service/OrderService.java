package service;

import db.DBConnectionProvider;
import model.Customer;
import model.Order;
import model.OrderItem;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class OrderService {

    private Connection connection = DBConnectionProvider.getInstance().getConnection();


    public void addOrder(Order order) throws SQLException {
        String sql = "INSERT INTO order(costomer_id,total_price,status) VALUES (?,?,?)  ";
        try (PreparedStatement preparedStatement = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            preparedStatement.setInt(1, order.getCustomer().getId());
            preparedStatement.setDouble(2, order.getTotalPrice());
            preparedStatement.setString(3, order.getStatus());
            preparedStatement.executeUpdate();
            ResultSet resultSet = preparedStatement.getGeneratedKeys();
            if (resultSet.next()) {
                order.setId(resultSet.getInt("id"));

            }

        } catch (SQLException e) {
            e.printStackTrace();
        }


    }

    public List<Order> allOrders() {
        String sql = "SELECT * FROM order";
        List<Order> orders = new ArrayList<>();
        try (Statement statement = connection.createStatement()) {
            statement.executeQuery(sql);
            ResultSet resultSet = statement.getResultSet();
            while (resultSet.next()) {
                Order order = new Order();
                order.setId(resultSet.getInt("id"));
                order.setCustomer(new Customer());
                order.setTotalPrice(resultSet.getDouble("total_price"));
                order.setStatus(resultSet.getString("status"));
                orders.add(order);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return orders;
    }

    public void updateOrderStatus(Order order) {
        String sql = "UPDATE order SET status=? WHERE id=?";
        try (PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setString(1, order.getStatus());
            preparedStatement.setInt(2, order.getId());
            preparedStatement.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void autoSumOrders(Order order) {
        double total = 0.0;
        for (OrderItem item : order.getItems()) {
            total += item.getQuantity() * item.getPrice();


        }
        order.setTotalPrice(total);
    }

    public Order getOrderById(int orderId) {
        String sqlOrder = "SELECT * FROM orders WHERE order_id = ?";
        String sqlItems = "SELECT * FROM order_items WHERE order_id = ?";
        Order order = null;

        try (PreparedStatement orderStmt = connection.prepareStatement(sqlOrder)) {
            orderStmt.setInt(1, orderId);
            ResultSet orderRs = orderStmt.executeQuery();

            if (orderRs.next()) {
                order = new Order();
                order.setId(orderRs.getInt("order_id"));
                order.setStatus(orderRs.getString("status"));
                order.setTotalPrice(orderRs.getDouble("total_price"));


                List<OrderItem> items = new ArrayList<>();
                try (PreparedStatement itemStmt = connection.prepareStatement(sqlItems)) {
                    itemStmt.setInt(1, orderId);
                    ResultSet itemRs = itemStmt.executeQuery();
                    while (itemRs.next()) {
                        OrderItem item = new OrderItem();
                        item.setId(itemRs.getInt("item_id"));
                        item.setQuantity(itemRs.getInt("quantity"));
                        item.setPrice(itemRs.getDouble("price"));
                        items.add(item);
                    }
                }
                order.setItems(items);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return order;
    }


}
