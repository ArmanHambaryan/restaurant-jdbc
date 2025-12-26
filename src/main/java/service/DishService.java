package service;

import db.DBConnectionProvider;
import model.Dish;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class DishService {

    private Connection connection = DBConnectionProvider.getInstance().getConnection();


    public void addDish(Dish dish) {

        String sql = "INSERT INTO dish (name, price) VALUES (?, ?)";
        try (PreparedStatement preparedStatement = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            preparedStatement.setString(1, dish.getName());
            preparedStatement.setDouble(2, dish.getPrice());
            preparedStatement.execute();
            ResultSet resultSet = preparedStatement.getGeneratedKeys();
            if (resultSet.next()) {
                int id = resultSet.getInt(1);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

    }

    public void deleteDish(int id) {
        String sql = "DELETE FROM dish WHERE id = ?";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, id);
            statement.executeUpdate();


        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void updateDish(Dish dish) {
        String sql = "UPDATE dish SET name = ?, price = ? WHERE id = ?";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, dish.getName());
            statement.setDouble(2, dish.getPrice());
            statement.setInt(3, dish.getId());
            statement.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void updateDishInOrder(Dish dish) {
        String sql = "UPDATE dish SET name = ?, price = ? WHERE id = ?";
        try (PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setString(1, dish.getName());
            preparedStatement.setDouble(2, dish.getPrice());
            preparedStatement.setInt(3, dish.getId());
            preparedStatement.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public List<Dish> printMenuOrderInCategory() {
        String sql = "SELECT * FROM dish ORDER BY category ASC";
        List<Dish> dishList = new ArrayList<>();
        try (Statement statement = connection.createStatement()) {
            statement.executeQuery(sql);
            ResultSet resultSet = statement.getResultSet();
            while (resultSet.next()) {
                Dish dish1 = new Dish();
                dish1.setId(resultSet.getInt("id"));
                dish1.setName(resultSet.getString("name"));
                dish1.setPrice(resultSet.getDouble("price"));
                dish1.setCategory(resultSet.getString("category"));
                dishList.add(dish1);


            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return dishList;

    }
}
