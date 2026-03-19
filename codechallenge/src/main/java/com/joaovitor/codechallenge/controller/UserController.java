package com.joaovitor.codechallenge.controller;

import com.joaovitor.codechallenge.DTO.TaskResponse;
import com.joaovitor.codechallenge.DTO.UserRequest;
import com.joaovitor.codechallenge.DTO.UserResponse;
import com.joaovitor.codechallenge.service.TaskService;
import com.joaovitor.codechallenge.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/users")
public class UserController {

    private final UserService userService;

    private final TaskService taskService;

    @PostMapping
    public ResponseEntity<UserResponse> createUser(@RequestBody @Valid UserRequest userRequest){
        UserResponse response = userService.createUser(userRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/{id}/tasks")
    public ResponseEntity<List<TaskResponse>> findTasksByUserId(@PathVariable Long id){
        List<TaskResponse> response = taskService.findAllTasksByUserId(id);
        return ResponseEntity.ok(response);
    }


}
