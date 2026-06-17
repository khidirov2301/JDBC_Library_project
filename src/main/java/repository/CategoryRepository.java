package repository;

import entities.Book;
import entities.Category;

import java.sql.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class CategoryRepository {


    public Category getCategoryByName(String name){
        try(Connection connection = DbConnection.getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement("select * from category where name = ?");
        ){
            preparedStatement.setString(1,name);
            try(ResultSet resultSet = preparedStatement.executeQuery()){
                if (resultSet.next()){
                    Category category = new Category();
                    category.setId(resultSet.getInt("id"));
                    category.setName(resultSet.getString("name"));
                    category.setCreated_date(resultSet.getTimestamp("created_date").toLocalDateTime());
                    category.setIs_visible(resultSet.getBoolean("is_visible"));
                    return category;
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
            return null;
    }

    public void save(Category category) {
        try(Connection connection = DbConnection.getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement("insert into category(name,created_date,is_visible) " +
                    "values (?,?,?); ")
        ){
            preparedStatement.setString(1, category.getName());
            preparedStatement.setTimestamp(2, Timestamp.valueOf(category.getCreated_date()));
            preparedStatement.setBoolean(3,category.getIs_visible());
            int n = preparedStatement.executeUpdate();
            if (n != 0){
                System.out.println("Category is created");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public List<Category> getList() {
        List<Category> categoryList = new ArrayList<>();
        try (Connection connection = DbConnection.getConnection();
             Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery("select * from category where is_visible = true")
        ){
           while (resultSet.next()){
               Category category = new Category();
               category.setId(resultSet.getInt("id"));
               category.setName(resultSet.getString("name"));
               category.setCreated_date(resultSet.getTimestamp("created_date").toLocalDateTime());
               category.setIs_visible(resultSet.getBoolean("is_visible"));
               categoryList.add(category);
           }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
            return categoryList;
    }

    public int deleteCategoryById(int id) {
        try(Connection connection = DbConnection.getConnection();
            Statement statement = connection.createStatement();
        ){
            return statement.executeUpdate("update category set is_visible = false where id = " + id);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public Category getCategoryById(int categoryId) {
        try(Connection connection = DbConnection.getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement("select * from category where id = ?")
        ){
            preparedStatement.setInt(1,categoryId);
            try (ResultSet resultSet = preparedStatement.executeQuery()){
                if (resultSet.next()){
                   Category category = new Category();
                   category.setId(resultSet.getInt("id"));
                   category.setName(resultSet.getString("name"));
                   category.setCreated_date(resultSet.getTimestamp("created_date").toLocalDateTime());
                   category.setIs_visible(resultSet.getBoolean("is_visible"));
                   return category;
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
                return null;
    }
}
