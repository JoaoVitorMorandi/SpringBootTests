package com.joaovitor.codechallenge.DTO;

import com.joaovitor.codechallenge.entity.Task;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class UserRequest {

    @NotBlank
    private String name;
}
