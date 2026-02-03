package com.example.agrilink.models;

import java.sql.Timestamp;

public class Log{

    private final String user;
    private final int id;
    private final Timestamp time;

    public Log(String user, int id, Timestamp time) {
        this.user = user;
        this.id = id;
        this.time = time;
    }

    public String getUser() {
        return user;
    }

    public int getId() {
        return id;
    }

    public Timestamp getTime() {
        return time;
    }
}
