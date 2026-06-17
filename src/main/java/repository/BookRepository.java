package repository;

import entities.Book;
import entities.Profile;
import entities.StudentBook;
import enums.ProfileStatus;
import enums.StudentBookStatus;

import java.sql.*;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class BookRepository {


    public int saveBook(Book book) {
        try(Connection connection = DbConnection.getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement("insert into book(title,author,category_id" +
                    ",published_date,available_days,created_date,is_visible)" +
                    "values (?,?,?,?,?,?,?)");
        ){
            preparedStatement.setString(1,book.getTitle());
            preparedStatement.setString(2,book.getAuthor());
            preparedStatement.setInt(3,book.getCategoryId());
            preparedStatement.setDate(4,Date.valueOf(book.getPublishedDate()));
            preparedStatement.setInt(5,book.getAvailableDays());
            preparedStatement.setTimestamp(6, Timestamp.valueOf(book.getCreatedDate()));
            preparedStatement.setBoolean(7,true);
            int num = preparedStatement.executeUpdate();
            return num;

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }


    public List<Book> getBookList() {
        List<Book> bookList = new ArrayList<>();
        try(Connection connection = DbConnection.getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement("select b.*,c.name from book b inner join category c " +
                    "on b.category_id = c.id " +
                    "where b.is_visible = true order by b.id asc");
            ResultSet resultSet = preparedStatement.executeQuery();
        ){
            while (resultSet.next()){
                Book book = new Book();
                book.setId(resultSet.getInt("id"));
                book.setTitle(resultSet.getString("title"));
                book.setAuthor(resultSet.getString("author"));
                book.setCategoryId(resultSet.getInt("category_id"));
                book.setPublishedDate(resultSet.getDate("published_date").toLocalDate());
                book.setAvailableDays(resultSet.getInt("available_days"));
                book.setVisible(resultSet.getBoolean("is_visible"));
                book.setCreatedDate(resultSet.getTimestamp("created_date").toLocalDateTime());
                book.setCategoryName(resultSet.getString("name"));
                bookList.add(book);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
            return bookList;

    }

    public List<Book> searchBook(String str) {
        List<Book> bookList = new ArrayList<>();
        try(Connection connection = DbConnection.getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement
                    ("select b.*,c.name as category_name from book b inner join category c on b.category_id = c.id " +
                    " where lower(title) like ? or lower(author) like ? and b.is_visible = true ");
        ){
            String s = "%" + str + "%";
            preparedStatement.setString(1,s);
            preparedStatement.setString(2,s);

            try(ResultSet resultSet = preparedStatement.executeQuery();){
                while (resultSet.next()){
                    Book book = new Book();
                    book.setId(resultSet.getInt("id"));
                    book.setTitle(resultSet.getString("title"));
                    book.setAuthor(resultSet.getString("author"));
                    book.setCategoryId(resultSet.getInt("category_id"));
                    book.setPublishedDate(resultSet.getDate("published_date").toLocalDate());
                    book.setAvailableDays(resultSet.getInt("available_days"));
                    book.setVisible(resultSet.getBoolean("is_visible"));
                    book.setCreatedDate(resultSet.getTimestamp("created_date").toLocalDateTime());
                    book.setCategoryName(resultSet.getString("category_name"));
                    bookList.add(book);
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
            return bookList;
    }

    public int deleteBook(int num) {
        try(Connection connection = DbConnection.getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement("update book set is_visible = false where id = ?");
        ){
            preparedStatement.setInt(1,num);
          return preparedStatement.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }

    public Book getBookById(int bId) {
        try(Connection connection = DbConnection.getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement("select * from book where id = ?")
        ) {
            preparedStatement.setInt(1,bId);

            try(ResultSet resultSet = preparedStatement.executeQuery();){
                if (resultSet.next()){
                    Book book = new Book();
                    book.setId(resultSet.getInt("id"));
                    book.setTitle(resultSet.getString("title"));
                    book.setAuthor(resultSet.getString("author"));
                    book.setCategoryId(resultSet.getInt("category_id"));
                    book.setPublishedDate(resultSet.getDate("published_date").toLocalDate());
                    book.setAvailableDays(resultSet.getInt("available_days"));
                    book.setVisible(resultSet.getBoolean("is_visible"));
                    book.setCreatedDate(resultSet.getTimestamp("created_date").toLocalDateTime());
                    return book;
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
            return null;
    }

    public List<StudentBook> booksOnHandAllStudents() {
        List<StudentBook> studentBookList = new LinkedList<>();
        try(Connection connection = DbConnection.getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement
           ("select b.id as bookId, b.title,b.author,c.name as category_name,sb.deadline_date,sb.created_date," +
                   "     p.id as profile_id,p.name,p.surname,p.phone" +
                    "    from student_book sb" +
                    "    inner join book b on sb.book_id = b.id" +
                    "    inner join category c on b.category_id = c.id" +
                    "    inner join profile p on sb.student_id = p.id" +
                    "    where sb.status = 'TAKEN' AND p.role = 'STUDENT'");
            ResultSet resultSet = preparedStatement.executeQuery()
        ){
            while(resultSet.next()){
                Book book = new Book();
                book.setId(resultSet.getInt("bookId"));
                book.setTitle(resultSet.getString("title"));
                book.setAuthor(resultSet.getString("author"));
                book.setCategoryName(resultSet.getString("category_name"));

                Profile profile = new Profile();
                profile.setId(resultSet.getInt("profile_id"));
                profile.setName(resultSet.getString("name"));
                profile.setSurname(resultSet.getString("surname"));
                profile.setPhone(resultSet.getString("phone"));

                StudentBook studentBook = new StudentBook();
                studentBook.setCreateDate(resultSet.getTimestamp("created_date").toLocalDateTime());
                studentBook.setDeadlineDate(resultSet.getTimestamp("deadline_date").toLocalDateTime());
                studentBook.setBook(book);
                studentBook.setProfile(profile);
                studentBookList.add(studentBook);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
            return studentBookList;
    }

    public List<StudentBook> bookHistory(int bId) {
        List<StudentBook> studentBookList = new LinkedList<>();
        try(Connection connection = DbConnection.getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement
                    ("select b.id as bookId, b.title,b.author,c.name as category_name,sb.status,sb.created_date,sb.returned_date," +
                            "     p.name,p.surname,p.phone" +
                            "    from student_book sb" +
                            "    inner join book b on sb.book_id = b.id" +
                            "    inner join category c on b.category_id = c.id" +
                            "    inner join profile p on sb.student_id = p.id" +
                            "    where p.role = 'STUDENT' and b.id = ?");

        ){
            preparedStatement.setInt(1,bId);
            ResultSet resultSet = preparedStatement.executeQuery();
            while (resultSet.next()){
                Book book = new Book();
                book.setId(resultSet.getInt("bookId"));
                book.setTitle(resultSet.getString("title"));
                book.setAuthor(resultSet.getString("author"));
                book.setCategoryName(resultSet.getString("category_name"));

                Profile profile = new Profile();
                profile.setName(resultSet.getString("name"));
                profile.setSurname(resultSet.getString("surname"));

                StudentBook studentBook = new StudentBook();
                studentBook.setCreateDate(resultSet.getTimestamp("created_date").toLocalDateTime());
                if (resultSet.getTimestamp("returned_date") != null){
                    studentBook.setReturnedDate(resultSet.getTimestamp("returned_date").toLocalDateTime());
                }

                studentBook.setStudentBookStatus(StudentBookStatus.valueOf(resultSet.getString("status")));
                studentBook.setBook(book);
                studentBook.setProfile(profile);
                studentBookList.add(studentBook);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return studentBookList;

    }

    public List<StudentBook> bestBooks() {
        List<StudentBook> studentBookList = new LinkedList<>();
        try(Connection connection = DbConnection.getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement
                    ("select b.id as book_id,b.title,b.author,c.name as category_name,sb.taken_count from (select book_id,count(book_id) as taken_count from student_book  group by book_id limit 3) as sb\n" +
                            "    inner join book b on sb.book_id = b.id" +
                            "    inner join category c on b.category_id = c.id order by sb.taken_count desc");

        ){

            ResultSet resultSet = preparedStatement.executeQuery();
            while (resultSet.next()){
                Book book = new Book();
                book.setId(resultSet.getInt("book_id"));
                book.setTitle(resultSet.getString("title"));
                book.setAuthor(resultSet.getString("author"));
                book.setCategoryName(resultSet.getString("category_name"));

                StudentBook studentBook = new StudentBook();
                studentBook.setTakenCount(resultSet.getInt("taken_count"));
                studentBook.setBook(book);
                studentBookList.add(studentBook);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return studentBookList;

    }

    public List<Book> getBooksByCategoryId(int categoryId) {
        List<Book> bookList = new ArrayList<>();
        try(Connection connection = DbConnection.getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement
                    ("select b.*,c.name as category_name from book b inner join category c on b.category_id = c.id " +
                            " where b.category_id = ? and b.is_visible = true ");
        ){
            preparedStatement.setInt(1,categoryId);

            try(ResultSet resultSet = preparedStatement.executeQuery();){
                while (resultSet.next()){
                    Book book = new Book();
                    book.setId(resultSet.getInt("id"));
                    book.setTitle(resultSet.getString("title"));
                    book.setAuthor(resultSet.getString("author"));
                    book.setCategoryId(resultSet.getInt("category_id"));
                    book.setPublishedDate(resultSet.getDate("published_date").toLocalDate());
                    book.setAvailableDays(resultSet.getInt("available_days"));
                    book.setVisible(resultSet.getBoolean("is_visible"));
                    book.setCreatedDate(resultSet.getTimestamp("created_date").toLocalDateTime());
                    book.setCategoryName(resultSet.getString("category_name"));
                    bookList.add(book);
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return bookList;

    }
}
