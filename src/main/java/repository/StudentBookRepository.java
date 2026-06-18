package repository;

import container.ComponentContainer;
import entities.Book;
import entities.StudentBook;
import enums.StudentBookStatus;
import utils.DbConnection;

import java.sql.*;
import java.util.LinkedList;
import java.util.List;

public class StudentBookRepository {


    public int save(StudentBook studentBook) {
        try(Connection connection = DbConnection.getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement("insert into student_book" +
                    " (student_id,book_id,created_date,status,deadline_date)" +
                    " values(?,?,?,?,?) ")
        ){
            preparedStatement.setInt(1,studentBook.getStudentId());
            preparedStatement.setInt(2,studentBook.getBookId());
            preparedStatement.setTimestamp(3,Timestamp.valueOf(studentBook.getCreateDate()));
            preparedStatement.setString(4,(studentBook.getStudentBookStatus()).toString());
            preparedStatement.setTimestamp(5,Timestamp.valueOf(studentBook.getDeadlineDate()));
            return preparedStatement.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public List<StudentBook> studentBookOnHand(int sId){
        List<StudentBook> studentBookList = new LinkedList<>();
        try(Connection connection = DbConnection.getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement
            ("select sb.id,sb.created_date,sb.deadline_date,b.id as bookId,b.title,b.author,b.published_date,b.available_days,b.category_id,c.name as category_name " +
                    "         from student_book sb" +
                    "         inner join book b on sb.book_id = b.id" +
                    "         inner join category c on c.id = b.category_id" +
                    "         where student_id = ? and status = 'TAKEN' order by sb.created_date desc ")
        ){
            preparedStatement.setInt(1,sId);
            try(ResultSet resultSet = preparedStatement.executeQuery()){
                while (resultSet.next()){
                    StudentBook studentBook = new StudentBook();
                    studentBook.setId(resultSet.getInt("id"));
                    studentBook.setCreateDate(resultSet.getTimestamp("created_date").toLocalDateTime());
                    studentBook.setDeadlineDate(resultSet.getTimestamp("deadline_date").toLocalDateTime());

                    Book book = new Book();
                    book.setId(resultSet.getInt("bookId"));
                    book.setTitle(resultSet.getString("title"));
                    book.setAuthor(resultSet.getString("author"));
                    book.setCategoryName(resultSet.getString("category_name"));
                    book.setCategoryId(resultSet.getInt("category_id"));
                    book.setAvailableDays(resultSet.getInt("available_days"));
                    studentBook.setBook(book);
                    studentBookList.add(studentBook);
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return studentBookList;
    }

    public StudentBook getStudentBook(int currentId, int bId) {
        try(Connection connection = DbConnection.getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement
                    ("select * from student_book where book_id = ? and student_id = ? and status = 'TAKEN'")
        ){
            preparedStatement.setInt(1,bId);
            preparedStatement.setInt(2,currentId);
            try(ResultSet resultSet = preparedStatement.executeQuery()){
                if (resultSet.next()){
                    StudentBook studentBook = new StudentBook();
                    studentBook.setId(resultSet.getInt("id"));
                    studentBook.setCreateDate(resultSet.getTimestamp("created_date").toLocalDateTime());
                    studentBook.setDeadlineDate(resultSet.getTimestamp("deadline_date").toLocalDateTime());
                    studentBook.setStudentBookStatus(StudentBookStatus.valueOf(resultSet.getString("status")));
                    return studentBook;
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return null;
    }

    public int returnBook(int studentId) {
        try(Connection connection = DbConnection.getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement
                    ("update student_book set returned_date = current_timestamp , status = 'RETURNED' where id = ?")
        ) {
            preparedStatement.setInt(1,studentId);
            return preparedStatement.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }

    public List<StudentBook> takenBookHistory() {
        List<StudentBook> studentBookList = new LinkedList<>();
        try(Connection connection = DbConnection.getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement
                    ("select sb.id,sb.created_date,sb.returned_date,b.id as bookId,b.title,b.author,b.published_date,b.available_days,b.category_id,c.name as category_name " +
                            "         from student_book sb" +
                            "         inner join book b on sb.book_id = b.id" +
                            "         inner join category c on c.id = b.category_id" +
                            "         where student_id = ? order by sb.created_date desc ")
        ){
            preparedStatement.setInt(1, ComponentContainer.currentProfile.getId());
            try(ResultSet resultSet = preparedStatement.executeQuery()){
                while (resultSet.next()){
                    Book book = new Book();
                    book.setId(resultSet.getInt("bookId"));
                    book.setTitle(resultSet.getString("title"));
                    book.setAuthor(resultSet.getString("author"));
                    book.setCategoryName(resultSet.getString("category_name"));
                    book.setCategoryId(resultSet.getInt("category_id"));
                    book.setAvailableDays(resultSet.getInt("available_days"));

                    StudentBook studentBook = new StudentBook();
                    studentBook.setId(resultSet.getInt("id"));
                    studentBook.setCreateDate(resultSet.getTimestamp("created_date").toLocalDateTime());
                    studentBook.setBook(book);
                    if (resultSet.getTimestamp("returned_date") != null){
                        studentBook.setReturnedDate(resultSet.getTimestamp("returned_date").toLocalDateTime());
                    }

                    studentBookList.add(studentBook);
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return studentBookList;

    }
}
