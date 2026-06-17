package service;

import entities.Book;
import entities.Category;
import entities.StudentBook;
import repository.BookRepository;

import java.time.LocalDateTime;
import java.util.List;

import static container.ComponentContainer.bookRepository;
import static container.ComponentContainer.categoryRepository;

public class BookService {

    public void add(Book book) {

        if (!isValid(book)){
            return;
        }

        Category category = categoryRepository.getCategoryById(book.getCategoryId());
        if (category == null){
            System.out.println("Category not found");
            return;
        }

        book.setCreatedDate(LocalDateTime.now());
        book.setVisible(true);
        int n = bookRepository.saveBook(book);
    }

    public boolean isValid(Book book){
        if (book.getAuthor() == null || book.getAuthor().isBlank() || book.getAuthor().trim().length() < 3){
            return false;
        }

        if (book.getTitle() == null || book.getTitle().isBlank() || book.getTitle().trim().length() < 3){
            return false;
        }

        if ( book.getAvailableDays() <= 0){
            return false;
        }
        return true;
    }

    public List<Book> getBookList() {
       return bookRepository.getBookList();

    }

    public List<Book> searchBook(String str) {
        return bookRepository.searchBook(str);

    }

    public int delete(int num) {
        return bookRepository.deleteBook(num);

    }

    public List<StudentBook> booksOnHandAllStudents() {
        return bookRepository.booksOnHandAllStudents();

    }

    public List<StudentBook> bookHistory(int bId) {
        return bookRepository.bookHistory(bId);

    }

    public List<StudentBook> bestBooks() {
        return bookRepository.bestBooks();

    }
}
