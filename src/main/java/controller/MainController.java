package controller;

import entities.Book;
import entities.Category;
import entities.Profile;
import repository.TableRepository;
import service.InitService;
import utils.Md5Util;

import java.util.List;

import static container.ComponentContainer.*;
import static utils.ScannerUtil.getAction;

public class MainController {

    InitService initService = new InitService();
    TableRepository tableRepository = new TableRepository();
    private boolean t = true;
    public void start(){
        initService.initAdmin();
        initService.initTestStudent();
        initService.initTestStaff();
        if (t){
            tableRepository.createTable();
            t = false;
        }
        boolean b = true;
        while(b){
            showMenu();
            int action = getAction();
            switch (action){
                case 1 -> getBookList();
                case 2 -> search();
                case 3 -> byCategory();
                case 4 -> login();
                case 5 -> registration();
                case 0 -> b = false;
                default ->
                    System.out.println("Wrong number");
            }
        }
    }

    private void byCategory() {
        List<Category> categoryList = categoryService.getCategoryList();
        categoryList.forEach(System.out::println);
        System.out.print("Enter category id: ");
        int categoryId = scanner.nextInt();
        List<Book> bookList = categoryService.categoryById(categoryId);
        bookList.forEach(book -> System.out.println(
                "BookId: " + book.getId() + " Title: " + book.getTitle() + " Author: " + book.getAuthor()
                + " Category name: " + book.getCategoryName() + " published date:  " + book.getPublishedDate()
        ));

    }

    public void search(){
        System.out.print("Search: ");
        String query = scanner.nextLine().toLowerCase();
        List<Book> bookList = bookService.searchBook(query);
        bookList.forEach(System.out::println);
    }

    private void getBookList() {
        List<Book> bookList = bookService.getBookList();
        for (Book book : bookList) {
            System.out.println( "Id: "+ book.getId() + " Title: " + book.getTitle() + " Author: " + book.getAuthor()
            + " published_date: " + book.getPublishedDate() + " Category: " + book.getCategoryName());
        }
    }


    public void showMenu(){
        System.out.println("""
                *****Menu*****
                1.BookList
                2.Search
                3.By Category
                4.Login
                5.Registration
                0.Exit
                """);
    }

    private void registration() {
        System.out.print("Enter name: ");
        String name = scanner.next();

        System.out.print("Enter surname: ");
        String surname = scanner.next();

        System.out.print("Enter phone: ");
        String phone = scanner.next();

        System.out.print("Enter login: ");
        String login = scanner.next().toLowerCase();

        System.out.print("Enter password: ");
        String password = scanner.next().toLowerCase();
        String encode = Md5Util.encode(password);

        Profile profile = new Profile();

        profile.setName(name);
        profile.setSurname(surname);
        profile.setPhone(phone);
        if (encode != null){
            profile.setPassword(encode);
        }
        profile.setLogin(login);

        authService.registration(profile);
    }

    public void login(){
        System.out.print("Enter your login: ");
        String login = scanner.next().toLowerCase();
        System.out.print("Enter your password: ");
        String password = scanner.next().toLowerCase();
        authService.login(login,password);
    }
}
