package com.joaovitor.codechallenge.service;

import com.joaovitor.codechallenge.DTO.TaskPatch;
import com.joaovitor.codechallenge.DTO.TaskRequest;
import com.joaovitor.codechallenge.DTO.TaskResponse;
import com.joaovitor.codechallenge.entity.Task;
import com.joaovitor.codechallenge.entity.User;
import com.joaovitor.codechallenge.enums.TaskStatus;
import com.joaovitor.codechallenge.repository.TaskRepository;
import com.joaovitor.codechallenge.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TaskService {

    private final TaskRepository taskRepository;

    private final UserRepository userRepository;

    public TaskResponse createTask(TaskRequest request){
        Task task = mapTaskToEntity(request);
        Task savedTask = taskRepository.save(task);
        return mapTaskToResponse(savedTask);
    }

    public List<TaskResponse> getAllTasks(){
        return taskRepository.findAll()
                .stream()
                .map(this::mapTaskToResponse)
                .toList();
    }

    public TaskResponse findTaskById(Long id){
        return taskRepository.findById(id)
                .map(this::mapTaskToResponse)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Task not found"));
    }

    public void deleteTaskById(Long id){
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Task not found"));
        taskRepository.delete(task);
    }

    public TaskResponse updateTaskById(Long id, TaskRequest taskRequest){
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Task not found"));

        updateTask(task, taskRequest);
        Task savedTask =  taskRepository.save(task);
        return mapTaskToResponse(savedTask);
    }

    public List<TaskResponse> findAllTasksByStatus(TaskStatus status){
        return taskRepository.findAllTasksByStatus(status)
                .stream()
                .map(this::mapTaskToResponse)
                .toList();
    }

    public User findUserById(Long id){
        return userRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));
    }

    public List<TaskResponse> findAllTasksByUserId(Long userId){
        return taskRepository.findAllByUserId(userId)
                .stream()
                .map(this::mapTaskToResponse)
                .toList();
    }

    public TaskResponse patchTask(Long id, TaskPatch taskPatch){
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Task not found"));
        buildPatchedTask(taskPatch, task);
        Task patchedTask = taskRepository.save(task);
        return mapTaskToResponse(patchedTask);
    }

    public Page<TaskResponse> searchTask(TaskStatus status, String title, Pageable pageable){
        return taskRepository.searchTask(status, title, pageable)
                .map(this::mapTaskToResponse);
    }


    private void buildPatchedTask(TaskPatch taskPatch, Task task) {
        if(taskPatch.getTitle() != null && !taskPatch.getTitle().isBlank()){
            task.setTitle(taskPatch.getTitle());
        }

        if(taskPatch.getDescription() != null && !taskPatch.getDescription().isBlank()){
            task.setDescription(taskPatch.getDescription()) ;
        }

        if(taskPatch.getStatus() != null){
            task.setStatus(taskPatch.getStatus());
        }
    }

    private void updateTask(Task task, TaskRequest taskRequest){
        task.setStatus(taskRequest.getStatus());
        task.setDescription(taskRequest.getDescription());
        task.setTitle(taskRequest.getTitle());
    }

    private Task mapTaskToEntity(TaskRequest request){
        Task task = new Task();
        task.setTitle(request.getTitle());
        task.setDescription(request.getDescription());
        task.setStatus(request.getStatus());
        task.setUser(findUserById(request.getUserId()));
        return task;
    }

    private TaskResponse mapTaskToResponse(Task task){
        TaskResponse response = new TaskResponse();
        response.setId(task.getId());
        response.setTitle(task.getTitle());
        response.setDescription(task.getDescription());
        response.setStatus(task.getStatus());
        response.setCreatedAt(task.getCreatedAt());
        response.setUserId(task.getUser().getId());
        return response;
    }

//    Task task = taskRepository.findById(id)
//            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Task not found"));
}
