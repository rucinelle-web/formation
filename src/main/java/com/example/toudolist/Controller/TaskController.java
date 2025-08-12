package com.example.toudolist.Controller;

import com.example.toudolist.Dto.TaskDto;
import com.example.toudolist.Entity.Task;
import com.example.toudolist.Services.TaskService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/tasks")
@CrossOrigin("*")
public class TaskController {

    private TaskService taskService;
    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    @PostMapping("add")
    public Task ajouter(@RequestBody TaskDto dto) {
        Task task = taskService.ajouter(dto);
        return task;
    }

}
