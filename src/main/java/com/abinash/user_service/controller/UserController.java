package com.abinash.user_service.controller;

import com.abinash.user_service.model.User;
import com.abinash.user_service.model.UserRequest;
import com.abinash.user_service.model.UserResponse;
import com.abinash.user_service.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/v1")
public class UserController {
    private UserService userService;

    public UserController(UserService userService){
        this.userService = userService;
    }
    @PostMapping("/users")
    public ResponseEntity<UserResponse> createUser(@Valid @RequestBody UserRequest userRequest){
        User savedUser = userService.createUser(userRequest);
        UserResponse response= new UserResponse(savedUser.getId(),savedUser.getUsername(),savedUser.getEmail());
        return ResponseEntity.created(URI.create("/api/v1/users/"+savedUser.getId())).body(response);
    }

    @GetMapping("/users/{id}")
    public ResponseEntity<UserResponse> getUserById(@PathVariable long id){
        User userFetched = userService.fetchUserById(id);
        UserResponse response= new UserResponse(userFetched.getId(),userFetched.getUsername(),userFetched.getEmail());
        return ResponseEntity.status(HttpStatus.FOUND).body(response);
    }

    @GetMapping("/users/allUsers")
    public ResponseEntity<List<UserResponse>> getAllUsers(){
        List<UserResponse> users = userService.findAllUsers();
        return ResponseEntity.status(HttpStatus.OK).body(users);
     }

     @DeleteMapping("/users/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable long id){
        userService.deleteUserById(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

    @PutMapping("/users/{id}")
    public ResponseEntity<UserResponse> updateUser(@PathVariable long id,@Valid @RequestBody UserRequest userRequest){
        UserResponse userResponse = userService.updateUser(id,userRequest);
        return ResponseEntity.status(HttpStatus.ACCEPTED).body(userResponse);
    }
}
