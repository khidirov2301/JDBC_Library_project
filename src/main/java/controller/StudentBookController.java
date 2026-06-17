package controller;
import entities.Book;
import entities.StudentBook;

import java.util.List;

import static container.ComponentContainer.*;
import static utils.ScannerUtil.getAction;

public class StudentBookController {
    public void start(){
        boolean b = true;
        while (b){
            showMenu();
            int action = getAction();
            switch (action){
                case 1 -> getBookList();
                case 2 -> searchBook();
                case 3 -> takeBook();
                case 4 -> returnedBook();
                case 5 -> booksOnHand();
                case 6 -> takenBookHistory();
                case 0 -> b = false;
            }
        }
    }



    public void showMenu(){
        System.out.println("""
                1.BookList
                2.Search
                3.Take book
                4.Return book
                5.Books on hand
                6.Take book History
                0.Exit
                """);
    }

    private void takenBookHistory() {
        List<StudentBook> studentBookList = studentBookService.takenBookHistory();
        studentBookList.forEach(studentBook -> System.out.println("BookId: " +studentBook.getBook().getId()
        + " Title: " + studentBook.getBook().getTitle() + " Author: " + studentBook.getBook().getAuthor() +
                " Taken date: " + studentBook.getCreateDate() + " Returned date " + studentBook.getReturnedDate()
        ));
    }

    private void returnedBook() {
        System.out.print("Enter book id: ");
        int bId = scanner.nextInt();
        scanner.nextLine();
        int n = studentBookService.returnedBook(bId);
        if (n != 0){
            System.out.println("Book returned");
        }else {
            System.out.println("Book not returned");
        }
    }

    private void booksOnHand() {
        List<StudentBook> studentBookList = studentBookService.booksOnHand();
        studentBookList.forEach(studentBook->
                System.out.println("Book id: " + studentBook.getBook().getId() + " Title: " + studentBook.getBook().getTitle()
                + " Author: " + studentBook.getBook().getAuthor() + " Category: " + studentBook.getBook().getCategoryName()
                + " Taken date: " + studentBook.getCreateDate() + " Deadline: " +
                studentBook.getDeadlineDate()
                ));
    }


    private void takeBook() {
        System.out.print("Enter id: ");
        int id = scanner.nextInt();
        scanner.nextLine();
        int num = studentBookService.takeBook(id);
        if (num == 1){
            System.out.println("Book is taken");
        }else if (num == -1){
            System.out.println("You can not take more then 5 books");
        } else if (num == 0){
            System.out.println("Id of book is not exists");
        }
    }

    private void searchBook() {
        System.out.print("Search: ");
        String query = scanner.next();
        scanner.nextLine();
        List<Book> bookList = bookService.searchBook(query);
        bookList.forEach(System.out::println);
    }

    private void getBookList() {
        List<Book> bookList = bookService.getBookList();
        bookList.forEach(System.out::println);
    }
}
