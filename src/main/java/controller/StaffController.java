package controller;

import static container.ComponentContainer.*;
import static utils.ScannerUtil.getAction;

public class StaffController {

    public void start(){
        showMenu();
        int action = getAction();
        switch (action){
            case 1 -> bookController.start();
            case 2 -> studentController.start();
        }

    }

    public void showMenu(){
        System.out.println("""
                ****Staff menu****
                1.Book
                2.Student
                0.Exit
                """);
    }

}
