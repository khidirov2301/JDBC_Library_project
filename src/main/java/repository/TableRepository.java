package repository;

import utils.DbConnection;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

public class TableRepository {
    public void createTable(){
        String profile = "create table if not exists profile(" +
                "id serial primary key," +
                "name varchar(20) not null," +
                "surname varchar(20) not null," +
                "login varchar(20) not null," +
                "password varchar(35) not null," +
                "phone varchar(12) not null," +
                "status varchar(15) not null," +
                "role varchar(15) not null," +
                "created_date timestamp default now()" +
                ")";
        createTable(profile);
        String category = "create table if not exists category(" +
                "id serial primary key," +
                "name varchar(25) not null unique," +
                "created_date timestamp default now()," +
                "is_visible boolean default true " +
                ")";
        createTable(category);

        String book = "create table if not exists book(" +
                "id serial primary key," +
                "title varchar(25) not null," +
                "author varchar(25) not null," +
                "category_id int not null," +
                "published_date date," +
                "available_days int," +
                "created_date timestamp default now()," +
                "is_visible boolean default true," +
                "constraint fk_category_id foreign key(category_id) references category(id)" +
                ")";
        createTable(book);

        String studentBook = "create table if not exists student_book(" +
                "id serial primary key," +
                "student_id int," +
                "book_id int," +
                "created_date timestamp default now()," +
                "status varchar(10) not null," +
                "returned_date timestamp," +
                "foreign key(student_id) references profile(id)," +
                "foreign key(book_id) references book(id)" +
                ")";
        createTable(studentBook);
    }

    public void createTable(String sql){
        try (Connection connection = DbConnection.getConnection();
             Statement statement = connection.createStatement();
        )
        {
           statement.executeUpdate(sql);

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
