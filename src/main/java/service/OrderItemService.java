package service;

import db.DBConnectionProvider;
import model.Order;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class OrderItemService {

    private Order order = new Order();
    private Connection connection = DBConnectionProvider.getInstance().getConnection();


    public void printAllDishes() {
        String sql = "select * from order_item where order_id=? ";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, order.getId());
            try (ResultSet resultSet = statement.executeQuery()) {
                while (resultSet.next()) {
                    int dishId = resultSet.getInt("dish_id");
                    int quantity = resultSet.getInt("quantity");
                    double price = resultSet.getDouble("price");

                    System.out.println(resultSet.getString("dish_name")
                            + " " + resultSet.getString("quantity"
                            + " " + resultSet.getString("price")));
                }

            }


        } catch (SQLException e) {
            e.printStackTrace();
        }


    }
}
