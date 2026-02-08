package com.abinash.user_service.service;

import com.abinash.user_service.exception.ResourceNotFound;
import com.abinash.user_service.model.User;
import com.abinash.user_service.model.UserRequest;
import com.abinash.user_service.model.UserResponse;
import com.abinash.user_service.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    private UserRepository userRepository;

    public UserService(UserRepository userRepository){
        this.userRepository = userRepository;
    }

    public User createUser(UserRequest userRequest){
        User user= User.builder()
                .username(userRequest.name())
                .email(userRequest.email()).build();
        return userRepository.save(user);
    }

    public User fetchUserById(long id){
        User userFetched = userRepository.getById(id).orElseThrow(()-> new ResourceNotFound("No User Found with id: "+id));
        return userFetched;
    }

    public List<UserResponse> findAllUsers(){
        List<User> allUsers = userRepository.findAll();
        List<UserResponse> allUserResponse = new ArrayList<>();
        for(User user:allUsers){
            allUserResponse.add(new UserResponse(user.getId(),user.getUsername(),user.getEmail()));
        }
        return allUserResponse;
    }

    public void deleteUserById(long id){
        userRepository.deleteById(id);
    }

    public UserResponse updateUser(long id,UserRequest request){
        User userFetched = userRepository.getById(id).orElseThrow(() -> new ResourceNotFound("No User Found with id: "+id));
        userFetched.setEmail(request.email());
        userFetched.setUsername(request.name());
        User savedUser = userRepository.save(userFetched);
        return new UserResponse(savedUser.getId(),savedUser.getUsername(),savedUser.getEmail());
    }
}
