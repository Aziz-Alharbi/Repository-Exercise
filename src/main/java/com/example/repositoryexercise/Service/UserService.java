package com.example.repositoryexercise.Service;

import com.example.repositoryexercise.Api.ApiException;
import com.example.repositoryexercise.Model.User;
import com.example.repositoryexercise.Repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {

    //• Get all the Users
    //• Add new User
    //• Update User
    //• Delete User
    //• Check if username and password are correct
    //• Get user by email
    //• Get All users with specific role
    //• Get All users with specific age or above

    private final org.springframework.security.crypto.password.PasswordEncoder encoder =
            org.springframework.security.crypto.password.Pbkdf2PasswordEncoder.defaultsForSpringSecurity_v5_8();
    private final UserRepository userRepository;

    public List<User> getAll (){
        return userRepository.findAll();
    }

    public void addUser(User user){
        user.setPassword(encoder.encode(user.getPassword()));
        userRepository.save(user);
    }

    public void updateUser(Integer id, User user){
        User oldUser = userRepository.getById(id);

        if (oldUser == null){
            throw new ApiException("User not found !");
        }

        oldUser.setName(user.getName());
        oldUser.setUsername(user.getUsername());
        oldUser.setRole(user.getRole());
        oldUser.setPassword(encoder.encode(user.getPassword()));
        oldUser.setAge(user.getAge());
        oldUser.setEmail(user.getEmail());

        userRepository.save(oldUser);

    }

    public void deleteUser(Integer id){
        User user = userRepository.getById(id);

        if (user == null){
            throw new ApiException("User not found !");
        }

        userRepository.delete(user);
    }

    public void checkLogin(String username, String password){
        User user = userRepository.findByUsername(username);
        if (user == null || !encoder.matches(password, user.getPassword())) {
            throw new ApiException("Invalid credentials");
        }
    }

    public User emailUser(String email){
        return userRepository.findByEmail(email);
    }

    public List<User> roleUser(String role){
        return userRepository.findAllByRole(role);
    }

    public List<User> getUsersByAge(Integer age){
        return userRepository.findByAgeGreaterThanEqual(age);
    }













}
