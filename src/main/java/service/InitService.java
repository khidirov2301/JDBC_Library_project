package service;

import entities.Profile;
import enums.ProfileRole;
import enums.ProfileStatus;
import repository.ProfileRepository;
import utils.Md5Util;

import java.time.LocalDateTime;

import static container.ComponentContainer.profileRepository;

public class InitService {

    public void initAdmin(){
        String login = "Alijon";
        Profile res = profileRepository.getByLogin(login);
        if (res == null){
            Profile profile = new Profile();
            profile.setName("Admin");
            profile.setSurname("Adminov");
            profile.setLogin(login);
            profile.setPassword(Md5Util.encode("Ali123"));
            profile.setPhone("998971112233");
            profile.setRole(ProfileRole.ADMIN);
            profile.setStatus(ProfileStatus.ACTIVE);
            profile.setCreatedDate(LocalDateTime.now());
            profileRepository.insert(profile);
        }

    }

    public void initTestStudent(){

        String login = "Studentjon";
        ProfileRepository profileRepository = new ProfileRepository();
        Profile res = profileRepository.getByLogin(login);
        if (res == null){
            Profile profile = new Profile();
            profile.setName("Studentjon");
            profile.setSurname("Studentov");
            profile.setLogin(login);
            profile.setPassword(Md5Util.encode("student123"));
            profile.setPhone("998901111111");
            profile.setRole(ProfileRole.STUDENT);
            profile.setStatus(ProfileStatus.ACTIVE);
            profile.setCreatedDate(LocalDateTime.now());
            profileRepository.insert(profile);
        }

    }

    public void initTestStaff(){

        String login = "Staffjon";
        ProfileRepository profileRepository = new ProfileRepository();
        Profile res = profileRepository.getByLogin(login);
        if (res == null){
            Profile profile = new Profile();
            profile.setName("Staffjonbek");
            profile.setSurname("Staffov");
            profile.setLogin(login);
            profile.setPassword(Md5Util.encode("staff123"));
            profile.setPhone("998902222222");
            profile.setRole(ProfileRole.STAFF);
            profile.setStatus(ProfileStatus.ACTIVE);
            profile.setCreatedDate(LocalDateTime.now());
            profileRepository.insert(profile);
        }

    }
}
