package org.example.lab11.Controller;


import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.lab11.ApiResponse.ApiResponse;
import org.example.lab11.Model.User;
import org.example.lab11.Service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/users")
public class UserController {

    private final UserService userService;

    @GetMapping("/get")
    public List<User> getUsers(){
        return userService.getUsers();
    }

    @PostMapping("/add")
    public ResponseEntity<?> addUser(@RequestBody @Valid User user, Errors errors){
        if(errors.hasErrors()){
            return ResponseEntity.status(400).body(new ApiResponse(errors.getFieldError().getDefaultMessage()));
        }
        userService.addUser(user);
        return ResponseEntity.status(200).body(new ApiResponse("User added"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteUser(@PathVariable Integer id){
        userService.deleteUser(id);
        return ResponseEntity.status(200).body(new ApiResponse("User deleted"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateUser(@PathVariable Integer id,@RequestBody @Valid User user,Errors errors){
        if(errors.hasErrors()){
            return ResponseEntity.status(400).body(new ApiResponse(errors.getFieldError().getDefaultMessage()));
        }
        userService.updateUser(id,user);
        return ResponseEntity.status(200).body(new ApiResponse("User updated"));
    }

    @GetMapping("/get-user-by-credentials/{username}/{password}")
    public ResponseEntity<?> getUserByCredentials(@PathVariable String username,@PathVariable String password){
        return ResponseEntity.status(200).body(userService.getUserByUsernameAndPassword(username,password));
    }

    @PutMapping("/reset-password/{id}/{oldPassword}/{newPassword}")
    public ResponseEntity<?> resetPassword(@PathVariable Integer id,@PathVariable String oldPassword,@PathVariable String newPassword){
        userService.resetUserPassword(id,oldPassword,newPassword);
        return ResponseEntity.status(200).body(new ApiResponse("Password reset successfully"));
    }




}
