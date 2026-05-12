package org.example.lab11.Service;


import lombok.RequiredArgsConstructor;
import org.example.lab11.ApiResponse.ApiException;
import org.example.lab11.Model.User;
import org.example.lab11.Repository.UserRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {

    public final UserRepository userRepository;

    public List<User> getUsers(){
        return userRepository.findAll();
    }

    public void addUser(User user){
        userRepository.save(user);
    }

    public void deleteUser(Integer id){
        User user = userRepository.findUserById(id);
        if(user == null){
            throw new ApiException("User not found");
        }
        userRepository.delete(user);
    }

    public void updateUser(Integer id,User user){
        User oldUser = userRepository.findUserById(id);
        if(oldUser == null){
            throw new ApiException("User not found");
        }
        oldUser.setUsername(user.getUsername());
        oldUser.setPassword(user.getPassword());
        oldUser.setEmail(user.getEmail());
        userRepository.save(oldUser);
    }

    public User getUserByUsernameAndPassword(String username, String password){
        if(userRepository.findUserByUsernameAndPassword(username,password)==null){
            throw new ApiException("your credentials are wrong");
        }
        return userRepository.findUserByUsernameAndPassword(username,password);
    }

    public void resetUserPassword(Integer id,String oldPassword ,String newPassword){
        User user=userRepository.findUserById(id);
        if(user==null){
            throw new ApiException("User not found");
        }

        if(!user.getPassword().equals(oldPassword)){
            throw new ApiException("your password is wrong");
        }
        if(!newPassword.matches("^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@$!%*?&])[A-Za-z\\d@$!%*?&]{8,}$"))
            throw new ApiException("Password must contain at least 8 characters, one uppercase letter, one lowercase letter, one number and one special character");
        userRepository.resetUserPassword(id,newPassword);
    }

}
