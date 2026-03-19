package com.joaovitor.codechallenge;

import com.joaovitor.codechallenge.DTO.TaskResponse;
import com.joaovitor.codechallenge.entity.Task;
import com.joaovitor.codechallenge.entity.User;
import com.joaovitor.codechallenge.repository.TaskRepository;
import com.joaovitor.codechallenge.repository.UserRepository;
import com.joaovitor.codechallenge.service.TaskService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TaskServiceTest {

    @Mock
    private TaskRepository taskRepository;

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private TaskService taskService;

    @Test
    public void test_find_task_by_id() {
        User userMock = new User();
        userMock.setId(1L);

        Task taskMock = new Task();
        taskMock.setId(1234L);
        taskMock.setUser(userMock);

        when(taskRepository.findById(any())).thenReturn(Optional.of(taskMock));
        TaskResponse response = taskService.findTaskById(1234L);

        verify(taskRepository, times(1)).findById(any());
        assertEquals(taskMock.getId(), response.getId());
    }
}
