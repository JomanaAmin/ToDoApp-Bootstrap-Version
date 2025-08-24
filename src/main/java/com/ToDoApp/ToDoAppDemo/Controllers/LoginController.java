package com.ToDoApp.ToDoAppDemo.Controllers;

import com.ToDoApp.ToDoAppDemo.Services.AuthenticationService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class LoginController {

    private AuthenticationService authentication;


    public LoginController()
    {
        this.authentication=new AuthenticationService();
    }

    @RequestMapping(value="login",method = RequestMethod.GET)
    public String showLoginPage()
    {
        return "login";
    }

    @RequestMapping(value="login",method = RequestMethod.POST)
    public String validateLogIn(ModelMap model, @RequestParam String username, @RequestParam String password)
    {
        model.put("username",username);
        if(authentication.authenticate(username,password)){
            return "welcomePage";
        }
        model.put("error","Invalid log in credentials, please try again.");
        return "login";
    }
}
