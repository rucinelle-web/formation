package com.example.toudolist.Entity;

import com.example.toudolist.Enums.State;

public class Task {
    Long id;
    String name;
    String description;
    State state;

    public Task(Long id, String name, String description, State state) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.state = state;
    }
    public Task() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public State getState() {
        return state;
    }

    public void setState(State state) {
        this.state = state;
    }
}
