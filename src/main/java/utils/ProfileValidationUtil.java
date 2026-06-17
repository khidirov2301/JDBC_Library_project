package utils;

import entities.Profile;

public class ProfileValidationUtil {
    public static boolean isValid(Profile profile){

        if (profile.getName() == null || profile.getName().isBlank() || profile.getName().trim().length() < 3) {
            System.out.println("Name is wrong");
            return false;
        }

        if (profile.getSurname() == null || profile.getSurname().isBlank() || profile.getSurname().trim().length() < 3) {
            System.out.println("Surname is wrong");
            return false;
        }

        if (profile.getPassword() == null || profile.getPassword().isBlank() || profile.getPassword().trim().length() < 4) {
            System.out.println("Password is wrong");
            return false;
        }

        if (profile.getLogin() == null || profile.getLogin().isBlank() || profile.getLogin().trim().length() < 4) {
            System.out.println("Login is wrong");
            return false;
        }

        if (profile.getPhone() == null || profile.getPhone().isBlank() || profile.getPhone().trim().length() != 12 ||
                !profile.getPhone().startsWith("998") || !isDigit(profile.getPhone().toCharArray())) {
            System.out.println("Phone is wrong");
            return false;
        }

        return true;
    }

    public static boolean isDigit(char[] phone){
        for (char c : phone) {
            if (!Character.isDigit(c)){
                return false;
            }
        }
        return true;
    }
}
