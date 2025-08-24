package com.ToDoApp.ToDoAppDemo.Controllers;

import ch.qos.logback.core.model.Model;
import com.ToDoApp.ToDoAppDemo.Classes.ToDo;
import com.ToDoApp.ToDoAppDemo.Services.ToDoService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.RequestMapping;
@Controller
public class ToDoController {
    private ToDoService toDoService;

    public ToDoController(){
        toDoService=new ToDoService();
    }

    @RequestMapping("view-to-do-list")
    public String viewToDoList(ModelMap model){
        model.put("list",toDoService.getToDoList());
        for(ToDo todo : toDoService.getToDoList())
        {
            System.out.println(todo.getName());
        }
        return "viewToDoList";
    }

}
