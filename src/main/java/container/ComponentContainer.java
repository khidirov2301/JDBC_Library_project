package container;

import controller.*;
import entities.Profile;
import repository.BookRepository;
import repository.CategoryRepository;
import repository.ProfileRepository;
import repository.StudentBookRepository;
import service.*;
import utils.ScannerUtil;

import java.util.Scanner;

public class ComponentContainer {
    public static Scanner scanner = new Scanner(System.in);

    public static StaffController staffController = new StaffController();
    public static AdminController adminController = new AdminController();
    public static CategoryController categoryController = new CategoryController();
    public static BookController bookController = new BookController();
    public static ProfileController profileController = new ProfileController();
    public static StudentController studentController = new StudentController();
    public static StudentBookController studentBookController = new StudentBookController();

    public static AuthService authService = new AuthService();
    public static CategoryService categoryService = new CategoryService();
    public static BookService bookService = new BookService();
    public static ProfileService profileService = new ProfileService();
    public static StudentService studentService = new StudentService();
    public static StudentBookService studentBookService = new StudentBookService();

    public static ProfileRepository profileRepository = new ProfileRepository();
    public static CategoryRepository categoryRepository = new CategoryRepository();
    public static BookRepository bookRepository = new BookRepository();
    public static StudentBookRepository  studentBookRepository = new StudentBookRepository();

    public static Profile currentProfile;


}
