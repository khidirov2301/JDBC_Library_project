package service;
import entities.Profile;
import enums.ProfileRole;
import enums.ProfileStatus;
import utils.Md5Util;

import java.time.LocalDateTime;

import static container.ComponentContainer.*;
import static utils.ProfileValidationUtil.isValid;

public class AuthService {



    public void login(String login, String password) {
        Profile profile = profileRepository.getByLogin(login);
        if (profile == null){
            System.out.println("Login or password wrong");
            return;
        }
        String encode = Md5Util.encode(password);
        if (!encode.equals(profile.getPassword())){
            System.out.println("Login or password wrong");
            return;
        }

        if (profile.getStatus().equals(ProfileStatus.BLOCK)){
            System.out.println("You are blocked");
            return;
        }
        currentProfile = profile;
        if (profile.getRole().equals(ProfileRole.STUDENT)){
            studentBookController.start();
        }else if (profile.getRole().equals(ProfileRole.ADMIN)){
            adminController.start();
        }else if (profile.getRole().equals(ProfileRole.STAFF)){
            staffController.start();
        }
    }

    public void registration(Profile profile) {
        boolean valid = isValid(profile);
        if (!valid){
            return;
        }


        Profile res = profileRepository.getByLogin(profile.getLogin());
        if (res != null){
            System.out.println("Login is already exists");
            return;
        }
        profile.setCreatedDate(LocalDateTime.now());
        profile.setRole(ProfileRole.STUDENT);
        profile.setStatus(ProfileStatus.ACTIVE);
        int num = profileRepository.insert(profile);
        if (num != 0){
            System.out.println("Profile is added successfully");
        }
    }


}
