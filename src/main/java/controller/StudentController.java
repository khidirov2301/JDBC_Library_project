package controller;

import entities.Profile;

import java.util.List;

import static container.ComponentContainer.*;
import static utils.ScannerUtil.getAction;

public class StudentController {

    public void start(){
        boolean b = true;
        while(b) {
            showMenu();
            int action = getAction();
            switch (action) {
            case 1 -> getStudentList();
            case 2 -> searchStudent();
            case 3 -> blockStudent();
            case 4 -> activeStudent();
            case 5 -> studentBookController.start();
            case 0 -> b = false;
            }
        }
    }

    private void activeStudent() {
        System.out.print("Enter id: ");
        int num = scanner.nextInt();
        int n = studentService.activeStudent(num);
        if (n != 0){
            System.out.println("Student is activated");
        }
    }

    private void blockStudent() {
        System.out.print("Enter id: ");
        int num = scanner.nextInt();
        int n = studentService.blockStudent(num);
        if (n != 0){
            System.out.println("Student is Blocked");
        }
    }

    private void searchStudent() {
        System.out.print("Search: ");
        String query = scanner.next();
        List<Profile> studentList = studentService.searchStudent(query);
        studentList.forEach(System.out::println);

    }

    private void getStudentList() {
        List<Profile> studentList = studentService.getStudentList();
        studentList.forEach(System.out::println);

    }

    public void showMenu(){
            System.out.println("""
                    ****Student menu****
                    1.Student List
                    2.Search student
                    3.Block student
                    4.Active student
                    5.Student by hand
                    0.Exit
                    """);

    }

}
