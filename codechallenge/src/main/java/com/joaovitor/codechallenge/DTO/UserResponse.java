package com.joaovitor.codechallenge.DTO;

import com.joaovitor.codechallenge.entity.Task;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class UserResponse {

    private Long id;
    private String name;
    private List<Task> tasks;
}
