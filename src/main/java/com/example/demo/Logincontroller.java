package com.example.demo;

import com.example.demo.UserService;
import com.example.demo.model.Users;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class Logincontroller {

    @Autowired
    private UserService userService;

    @GetMapping("/login")
    public String login() {
        return "login";
    }

    @PostMapping("/login")
    public String login(@RequestParam String login, @RequestParam String password, Model model) {
    	
    	System.out.println("passed_username"+login);
    	System.out.println("pased_password"+password);
    	
    	Users user = userService.findByLogin(login);
    	
    	System.out.println("username_from_db"+user.getLogin());
    	System.out.println("password from db"+user.getPassword());

    	if ((user != null) && (user.getLogin()!=null&& user.getPassword() != null)  
    		&& (user.getPassword().equals(password) && user.getLogin().equals(login))) {
            return "success"; // Redirect to success page
        } else {
            model.addAttribute("error", "Invalid login or password");
            return "login"; // Return to login page with error
        }
    }
    
    @GetMapping("/registration")
    public String showRegistrationPage() {
        return "registration"; // Refers to registration.html
    }
    
    @PostMapping("/register")
    public String register(@RequestParam String login, @RequestParam String password,Model model)
     {
        
        // Check if user already exists
        if (userService.findByLogin(login) != null) {
            model.addAttribute("error", "Login already taken");
            return "login"; // Return to registration page
        }

        Users newUser = new Users();
        newUser.setLogin(login);
        newUser.setPassword(password); // Encode the password before saving!

        userService.saveUser(newUser);
        model.addAttribute("message", "Registration successful! Please log in.");
        return "login"; // Go to login page after successful registration
    }
}
