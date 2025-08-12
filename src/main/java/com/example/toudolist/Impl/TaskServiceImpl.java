package com.example.toudolist.Impl;

import com.example.toudolist.Dto.TaskDto;
import com.example.toudolist.Entity.Task;
import com.example.toudolist.Enums.State;
import com.example.toudolist.Services.TaskService;
import org.springframework.stereotype.Service;

@Service
public class TaskServiceImpl implements TaskService {
    @Override
    public Task ajouter(TaskDto dto) {
        return new Task(1L, dto.getName(), dto.getDescription(), dto.getState());
    }

    @Override
    public Task chercher(String name) {
        return new Task(1L, "Taf", "Travailler ajourd'hui", State.A_FAIRE);
    }
}
