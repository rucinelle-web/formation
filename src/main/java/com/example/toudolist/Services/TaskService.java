package com.example.toudolist.Services;

import com.example.toudolist.Dto.TaskDto;
import com.example.toudolist.Entity.Task;

public interface TaskService {
    public Task ajouter(TaskDto dto);
    public Task chercher(String name);
}
