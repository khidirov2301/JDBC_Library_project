package service;

import entities.Profile;
import enums.ProfileRole;
import enums.ProfileStatus;
import utils.Md5Util;
import utils.ProfileValidationUtil;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import static container.ComponentContainer.profileRepository;

public class ProfileService {

    public void addProfile(Profile profile) {
        if (!ProfileValidationUtil.isValid(profile)){
            return;
        }

        Profile existProfile = profileRepository.getByLogin(profile.getLogin());
        if (existProfile != null){
            System.out.println("This profile is already exists");
            return;
        }

        profile.setCreatedDate(LocalDateTime.now());
        profile.setStatus(ProfileStatus.ACTIVE);
        profile.setPassword(Md5Util.encode(profile.getPassword()));
        int num = profileRepository.insert(profile);
        if (num != 0){
            System.out.println("Profile is added successfully");
        }

    }

    public List<Profile> getProfileList() {
        List<Profile> list = new ArrayList<>();
        List<Profile> profileList = profileRepository.getProfileList();
        for (Profile profile: profileList){
            if (!profile.getRole().equals(ProfileRole.STUDENT)){
                list.add(profile);
            }
        }
            return list;

    }

    public List<Profile> searchProfile(String query) {
        /*List<Profile> profileList = profileRepository.searchProfile(query);
        List<Profile> profiles = new ArrayList<>();
        for (Profile profile : profileList) {
            if (!profile.getRole().equals(ProfileRole.STUDENT)){
                profiles.add(profile);
            }
        }
        return profiles;*/

       return profileRepository.searchProfile(query).stream().filter(profile->!ProfileRole.STUDENT.equals(profile.getRole())).toList();
    }

    public int changeProfileStatus(int num) {
        Profile profile = profileRepository.getProfileById(num);
        if (profile == null){
            System.out.println("Profile is not found");
            return 0;
        }
        if (profile.getStatus().equals(ProfileStatus.ACTIVE)){

            return profileRepository.changeProfileStatus(num,ProfileStatus.BLOCK);
        }else {
            return profileRepository.changeProfileStatus(num,ProfileStatus.ACTIVE);
        }


    }
}
