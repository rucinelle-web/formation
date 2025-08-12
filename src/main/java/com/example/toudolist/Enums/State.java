package com.example.toudolist.Enums;

public enum State {
    TERMINE("Terminée"),
    EN_COURS("En cours"),
    A_FAIRE("À faire");

    public String state;

    State(String state) {
        this.state = state;
    }

}
