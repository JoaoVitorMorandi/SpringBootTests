package com.joaovitor.codechallenge.service;

import com.joaovitor.codechallenge.DTO.UserRequest;
import com.joaovitor.codechallenge.DTO.UserResponse;
import com.joaovitor.codechallenge.entity.User;
import com.joaovitor.codechallenge.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    public UserResponse createUser(UserRequest userRequest){
        User user = mapUserToEntity(userRequest);
        User savedUser = userRepository.save(user);
        return mapUserToResponse(savedUser);
    }

    private UserResponse mapUserToResponse(User user){
        UserResponse response = new UserResponse();
        response.setId(user.getId());
        response.setName(user.getName());
        response.setTasks(user.getTasks());
        return response;
    }

    private User mapUserToEntity(UserRequest userRequest){
        User response = new User();
        response.setName(userRequest.getName());
        return response;
    }
}
