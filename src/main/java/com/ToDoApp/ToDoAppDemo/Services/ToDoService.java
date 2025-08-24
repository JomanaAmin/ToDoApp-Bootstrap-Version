package com.ToDoApp.ToDoAppDemo.Services;

import com.ToDoApp.ToDoAppDemo.Classes.ToDo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
@Service
public class ToDoService
{
    private static ArrayList<ToDo> toDoList;

    @Autowired
    public ToDoService()
    {
        this.toDoList=new ArrayList<>();
        this.getToDoList().add(new ToDo("Gym", LocalDate.now(), "work legs", false));
        this.getToDoList().add(new ToDo("Study", LocalDate.now(), "SQL server", false));
        this.getToDoList().add(new ToDo("Game", LocalDate.now(), "Persona 5 Royal", false));

    }


    public ArrayList<ToDo> getToDoList(){
        return toDoList;
    }
    public void addToDo(String name, String description, LocalDate targetDate, boolean status){
        toDoList.add(new ToDo(name, targetDate, description, status));
    }
}
