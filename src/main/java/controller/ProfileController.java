package controller;

import container.ComponentContainer;
import entities.Profile;
import enums.ProfileRole;

import java.util.List;

import static container.ComponentContainer.*;
import static utils.ScannerUtil.getAction;

public class ProfileController {
    public void start(){
        boolean b = true;
        while (b){
            showMenu();
            int action = getAction();
            switch (action){
                case 1 -> getProfileList();
                case 2 -> searchProfile();
                case 3 -> changeProfileStatus();
                case 4 -> addProfile();
                case 0 -> b = false;
            }
        }
    }

    public void showMenu(){
        System.out.println("""
                *****Profile*****
                1.Profile list
                2.Search profile
                3.Change profile status
                4.Add profile
                0.Exit
                """);
    }


    private void changeProfileStatus() {
        System.out.print("Enter ID: ");
        int num = scanner.nextInt();
        int res = profileService.changeProfileStatus(num);
        if (res != 0){
            System.out.println("Profile status changed");
        }else {
            System.out.println("Error");
        }
    }

    private void searchProfile() {
        System.out.print("Search: ");
        String query = scanner.next().toLowerCase();
        List<Profile> profileList = profileService.searchProfile(query);
        profileList.forEach(System.out::println);
    }

    private void addProfile() {
        System.out.print("Enter name: ");
        String name = scanner.next();

        System.out.print("Enter surname: ");
        String surname = scanner.next();

        System.out.print("Enter login: ");
        String login = scanner.next();

        System.out.print("Enter password: ");
        String password = scanner.next();

        System.out.print("Enter phone: ");
        String phone = scanner.next();

        System.out.print("Enter role(STAFF,ADMIN):");
        String role = scanner.next();
        ProfileRole profileRole;
        try {
                profileRole = ProfileRole.valueOf(role);
        } catch (IllegalArgumentException e) {
            System.out.println("wrong role entered.Possibly values(STAFF,ADMIN)");
            return;
        }

        Profile profile = new Profile();
        profile.setName(name);
        profile.setSurname(surname);
        profile.setLogin(login);
        profile.setPassword(password);
        profile.setPhone(phone);
        profile.setRole(profileRole);

        profileService.addProfile(profile);
    }

    private void getProfileList() {
        List<Profile> profileList = profileService.getProfileList();
        profileList.forEach(System.out::println);
    }

}
