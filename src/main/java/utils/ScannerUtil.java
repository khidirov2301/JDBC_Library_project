package utils;

import java.util.InputMismatchException;

import static container.ComponentContainer.scanner;

public class ScannerUtil {
    public static int getAction(){
        try {
            System.out.print("Enter action: ");
            int num = scanner.nextInt();
            scanner.nextLine();
            return num;
        }catch (InputMismatchException e){
            scanner.nextLine();
            System.out.println("Please enter number!");
            return -1;
        }
    }
}
