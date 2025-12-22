package com.Library.LibraryManagement.Controller;

import com.Library.LibraryManagement.Model.User;
import com.Library.LibraryManagement.Service.UserService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

@Controller
public class RegistrationController {

    @Autowired
    private UserService userService;

    @RequestMapping(value = "/register", method = RequestMethod.POST)
    public String register(User user) {
        boolean isAdmin = false;
        userService.registerUser(user, isAdmin);
        return "redirect:/login";
    }
}
