package com.joaovitor.codechallenge.controller;

import com.joaovitor.codechallenge.DTO.TaskPatch;
import com.joaovitor.codechallenge.DTO.TaskRequest;
import com.joaovitor.codechallenge.DTO.TaskResponse;
import com.joaovitor.codechallenge.enums.TaskStatus;
import com.joaovitor.codechallenge.service.TaskService;
import jakarta.validation.Valid;
import jakarta.websocket.server.PathParam;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController()
@RequiredArgsConstructor
@RequestMapping("/tasks")
public class TaskController {

    private final TaskService taskService;

    @PostMapping
    public ResponseEntity<TaskResponse> createTask(@Valid @RequestBody TaskRequest taskRequest) {
        TaskResponse response = taskService.createTask(taskRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public ResponseEntity<List<TaskResponse>> getAllTasks(){
        List<TaskResponse> response = taskService.getAllTasks();
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<TaskResponse> getTaskById(@PathVariable Long id){
        TaskResponse response = taskService.findTaskById(id);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTaskById(@PathVariable Long id){
        taskService.deleteTaskById(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<TaskResponse> updateTaskById(@PathVariable Long id, @Valid @RequestBody TaskRequest taskRequest){
        TaskResponse response = taskService.updateTaskById(id, taskRequest);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<List<TaskResponse>> findTasksByStatus(@PathVariable TaskStatus status){
        List<TaskResponse> response = taskService.findAllTasksByStatus(status);
        return ResponseEntity.ok(response);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<TaskResponse> patchTask(@PathVariable Long id, @RequestBody TaskPatch taskPatch){
        TaskResponse response = taskService.patchTask(id, taskPatch);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/search")
    public ResponseEntity<Page<TaskResponse>> searchTask(@RequestParam(required = false) TaskStatus status,
                                                        @RequestParam(required = false) String title,
                                                         @PageableDefault(size = 10, sort = "createdAt", direction = Sort.Direction.DESC) Pageable pageable){
        Page<TaskResponse> response = taskService.searchTask(status, title, pageable);
        return ResponseEntity.ok(response);
    }


}
