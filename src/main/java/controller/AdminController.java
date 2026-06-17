package controller;

import static container.ComponentContainer.*;
import static utils.ScannerUtil.getAction;

public class AdminController {

    public void start(){
        boolean b = true;
        while (b){
            showMenu();
            int action = getAction();
            switch (action) {
                case 1 -> bookController.start();
                case 2 -> categoryController.start();
                case 3 -> studentController.start();
                case 4 -> profileController.start();
                case 0 -> b = false;
            }
        }

    }


    public void showMenu(){
        System.out.println("""
                ****Admin menu****
                1.Book
                2.Category
                3.Student
                4.Profile
                0.Exit
                """);

    }

}
