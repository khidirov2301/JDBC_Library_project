package repository;

import entities.Profile;
import enums.ProfileRole;
import enums.ProfileStatus;

import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class ProfileRepository {

    public Profile getByLogin(String login){
        String sql = "select * from profile where lower(login) = ?";
        Profile profile = new Profile();
        try (Connection connection = DbConnection.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql);

        ){
            preparedStatement.setString(1,login.toLowerCase());
            try(ResultSet resultSet = preparedStatement.executeQuery()){
                if (resultSet.next()){

                    profile.setId(resultSet.getInt("id"));
                    profile.setName(resultSet.getString("name"));
                    profile.setSurname(resultSet.getString("surname"));
                    profile.setLogin(resultSet.getString("login"));
                    profile.setPassword(resultSet.getString("password"));
                    profile.setPhone(resultSet.getString("phone"));
                    profile.setStatus(ProfileStatus.valueOf(resultSet.getString("status")));
                    profile.setRole(ProfileRole.valueOf(resultSet.getString("role")));
                    profile.setCreatedDate(resultSet.getTimestamp("created_date").toLocalDateTime());
                    return profile;
                }
            }


        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public int insert(Profile profile){
        try(Connection connection = DbConnection.getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement("insert into profile(" +
                    "name,surname,login,password,phone,status,role,created_date)" +
                    "values (?,?,?,?,?,?,?,?)");
        ){
            preparedStatement.setString(1,profile.getName());
            preparedStatement.setString(2, profile.getSurname());
            preparedStatement.setString(3,profile.getLogin());
            preparedStatement.setString(4,profile.getPassword());
            preparedStatement.setString(5,profile.getPhone());
            preparedStatement.setString(6, String.valueOf(profile.getStatus()));
            preparedStatement.setString(7,String.valueOf(profile.getRole()));
            preparedStatement.setTimestamp(8, Timestamp.valueOf(profile.getCreatedDate()));
            return preparedStatement.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }

    public List<Profile> getProfileList() {
        List<Profile> profileList = new ArrayList<>();
        try(Connection connection = DbConnection.getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement("select * from profile");
            ResultSet resultSet = preparedStatement.executeQuery();
        ){
            while (resultSet.next()){
                Profile profile =new Profile();
                profile.setId(resultSet.getInt("id"));
                profile.setName(resultSet.getString("name"));
                profile.setSurname(resultSet.getString("surname"));
                profile.setLogin(resultSet.getString("login"));
                profile.setPassword(resultSet.getString("password"));
                profile.setPhone(resultSet.getString("phone"));
                profile.setStatus(ProfileStatus.valueOf(resultSet.getString("status")));
                profile.setRole(ProfileRole.valueOf(resultSet.getString("role")));
                profile.setCreatedDate(resultSet.getTimestamp("created_date").toLocalDateTime());
                profileList.add(profile);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
            return profileList;
    }

    public List<Profile> searchProfile(String query) {
        List<Profile> profileList = new ArrayList<>();
        query = "%" + query + "%";
        try(Connection connection = DbConnection.getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement("select * from profile" +
                    " where lower(name) like ? or lower(surname) like ? or phone like ?")
        ){
            preparedStatement.setString(1,query);
            preparedStatement.setString(2,query);
            preparedStatement.setString(3,query);
            try(ResultSet resultSet = preparedStatement.executeQuery()){
                while (resultSet.next()){
                    Profile profile = new Profile();
                    profile.setId(resultSet.getInt("id"));
                    profile.setName(resultSet.getString("name"));
                    profile.setSurname(resultSet.getString("surname"));
                    profile.setLogin(resultSet.getString("login"));
                    profile.setPassword(resultSet.getString("password"));
                    profile.setPhone(resultSet.getString("phone"));
                    profile.setStatus(ProfileStatus.valueOf(resultSet.getString("status")));
                    profile.setRole(ProfileRole.valueOf(resultSet.getString("role")));
                    profile.setCreatedDate(resultSet.getTimestamp("created_date").toLocalDateTime());
                    profileList.add(profile);
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
            return profileList;
    }

    public int changeProfileStatus(int num,ProfileStatus profileStatus) {
        try(Connection connection = DbConnection.getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement("update profile set status = ? where id = ?")
        ) {
            preparedStatement.setString(1,profileStatus.name());
            preparedStatement.setInt(2,num);
            return preparedStatement.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }


    }

    public Profile getProfileById(int num) {
        try(Connection connection = DbConnection.getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement("select * from profile where id = ?")
        ){
            preparedStatement.setInt(1,num);
            try(ResultSet resultSet = preparedStatement.executeQuery()){
                if (resultSet.next()){
                    Profile profile = new Profile();
                    profile.setId(resultSet.getInt("id"));
                    profile.setName(resultSet.getString("name"));
                    profile.setSurname(resultSet.getString("surname"));
                    profile.setLogin(resultSet.getString("login"));
                    profile.setPassword(resultSet.getString("password"));
                    profile.setPhone(resultSet.getString("phone"));
                    profile.setStatus(ProfileStatus.valueOf(resultSet.getString("status")));
                    profile.setRole(ProfileRole.valueOf(resultSet.getString("role")));
                    profile.setCreatedDate(resultSet.getTimestamp("created_date").toLocalDateTime());
                    return profile;
                }

            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
            return null;
    }
}
