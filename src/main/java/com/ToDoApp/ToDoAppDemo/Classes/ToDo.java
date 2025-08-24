package com.ToDoApp.ToDoAppDemo.Classes;

import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
public class ToDo
{
    private String name;
    private LocalDate targetDate;
    private String description;
    private boolean done;

    public ToDo(String name, LocalDate targetDate, String description, boolean done)
    {
        this.name=name;
        this.description=description;
        this.done=done;
        this.targetDate=targetDate;
    }
    public ToDo(){
        this("",null,"",false);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public LocalDate getTargetDate() {
        return targetDate;
    }

    public void setTargetDate(LocalDate targetDate) {
        this.targetDate = targetDate;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public boolean isDone() {
        return done;
    }

    public void setDone(boolean done) {
        this.done = done;
    }
}
