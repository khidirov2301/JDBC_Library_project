package controller;

import entities.Book;
import entities.StudentBook;

import java.time.LocalDate;
import java.util.List;

import static container.ComponentContainer.bookService;
import static container.ComponentContainer.scanner;
import static utils.ScannerUtil.getAction;

public class BookController {
    public void start(){
        boolean b = true;
        while (b){
            showMenu();
            int action = getAction();
            switch (action){
                case 1 -> getBookList();
                case 2 -> searchBook();
                case 3 -> addBook();
                case 4 -> deleteBook();
                case 5 -> booksOnHandAllStudents();
                case 6 -> bookHistory();
                case 7 -> bestBooks();
                case 0 -> b = false;
            }
        }

    }


    public void showMenu(){
        System.out.println("""
                ****Book****
                1.Book list
                2.Search
                3.Add book
                4.Remove book
                5.Books on hand
                6.Book history
                7.Best books
                0.Exit
                """);
    }

    private void bestBooks() {
        List<StudentBook> bestBookList = bookService.bestBooks();
        bestBookList.forEach(studentBook -> System.out.println(
                "BookId: " + studentBook.getBook().getId() + " Title: " + studentBook.getBook().getTitle()
                + " Author: " + studentBook.getBook().getAuthor() + " Category_name: " + studentBook.getBook().getCategoryName()
                + " Teken_book_count:  " + studentBook.getTakenCount()
        ));
    }

    private void bookHistory() {
        System.out.print("Enter book id: ");
        int bId = scanner.nextInt();
        List<StudentBook> studentBookList = bookService.bookHistory(bId);
        if (studentBookList.isEmpty()) {
            System.out.println("this id of book was not found");
            return;
        }
       studentBookList.forEach(studentBook ->  System.out.println("BookId: " + studentBook.getBook().getId() + " Title: " + studentBook.getBook().getTitle()
               + " Author: " + studentBook.getBook().getAuthor() + " CategoryName:  " + studentBook.getBook().getCategoryName()
               + " Created date: " + studentBook.getCreateDate() + " Returned date: " + studentBook.getReturnedDate()
               + " Status: " + studentBook.getStudentBookStatus()
               + " Name: " + studentBook.getProfile().getName() + " Surname: " + studentBook.getProfile().getSurname()));

    }

    private void booksOnHandAllStudents() {
        List<StudentBook> studentBookList = bookService.booksOnHandAllStudents();
        studentBookList.forEach(studentBook -> System.out.println(
                "BookId: " + studentBook.getBook().getId() + " Title: " + studentBook.getBook().getTitle()
                        + " Author: " + studentBook.getBook().getAuthor() + " CategoryName:  " + studentBook.getBook().getCategoryName()
                        + " Created date: " + studentBook.getCreateDate()
                        + " Deadline: " + studentBook.getDeadlineDate() + " StudentId:  " + studentBook.getProfile().getId()
                        + " Name: " + studentBook.getProfile().getName() + " Surname: " + studentBook.getProfile().getSurname()
                        + " Phone: " + studentBook.getProfile().getPhone()));

    }

    private void addBook() {
        System.out.print("Enter title: ");
        String title = scanner.next();
        scanner.nextLine();
        System.out.print("Enter author: ");
        String author = scanner.nextLine();

        System.out.print("Enter category id: ");
        int num = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Enter available days: ");
        int availableDays = scanner.nextInt();
        scanner.nextLine();

        System.out.println("Enter published date (yyyy-MM-dd): ");
        String publishedDate = scanner.nextLine();

        Book book = new Book();
        book.setTitle(title);
        book.setAuthor(author);
        book.setCategoryId(num);
        book.setAvailableDays(availableDays);
        book.setPublishedDate(LocalDate.parse(publishedDate));
        bookService.add(book);

    }

    private void deleteBook() {
        System.out.print("Enter book id: ");
        int num = scanner.nextInt();
        int res = bookService.delete(num);
        if (res != 0){
            System.out.println("Book is deleted successfully");
        }else {
            System.out.println("Book is not deleted");
        }
    }

    private void searchBook() {
        System.out.print("Enter book title or author: ");
        String str = scanner.nextLine().toLowerCase();
        List<Book> listBook =  bookService.searchBook(str);
        listBook.forEach(System.out::println);
    }

    private void getBookList() {
        List<Book> bookList = bookService.getBookList();
        bookList.forEach(System.out::println);
    }



}
