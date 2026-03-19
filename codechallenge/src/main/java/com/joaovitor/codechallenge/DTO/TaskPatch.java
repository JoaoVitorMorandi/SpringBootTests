package com.joaovitor.codechallenge.DTO;

import com.joaovitor.codechallenge.enums.TaskStatus;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class TaskPatch {

    private String title;
    private String description;
    private TaskStatus status;
}
