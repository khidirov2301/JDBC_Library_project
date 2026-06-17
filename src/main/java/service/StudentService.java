package service;

import container.ComponentContainer;
import entities.Profile;
import enums.ProfileRole;
import enums.ProfileStatus;

import java.util.ArrayList;
import java.util.List;

import static container.ComponentContainer.profileRepository;

public class StudentService {

    public List<Profile> getStudentList() {
        List<Profile> studentList = new ArrayList<>();
        List<Profile> profileList = profileRepository.getProfileList();
        for (Profile profile : profileList) {
            if (profile.getRole().equals(ProfileRole.STUDENT)){
                studentList.add(profile);
            }
        }
            return studentList;}

    public List<Profile> searchStudent(String query) {
       /* List<Profile> profileList = profileRepository.searchProfile(query);
        List<Profile> studentList = new ArrayList<>();
        for (Profile profile : profileList) {
            if (profile.getRole().equals(ProfileRole.STUDENT)){
                studentList.add(profile);
            }
        }
        return studentList;*/

        return profileRepository.searchProfile(query).stream().filter(profile -> {
           return ProfileRole.STUDENT.equals(profile.getRole());
        }).toList();
    }

    public int blockStudent(int num) {
        Profile profileById = profileRepository.getProfileById(num);
        if (profileById != null && !profileById.getRole().equals(ProfileRole.STUDENT)){
            System.out.println("You can change status for Students");
            return 0;
        }
        return profileRepository.changeProfileStatus(num, ProfileStatus.BLOCK);

    }

    public int activeStudent(int num) {
        Profile profileById = profileRepository.getProfileById(num);
        if (!profileById.getRole().equals(ProfileRole.STUDENT)){
            System.out.println("You can change status for Students");
            return 0;
        }
        return profileRepository.changeProfileStatus(num, ProfileStatus.ACTIVE);

    }
}
