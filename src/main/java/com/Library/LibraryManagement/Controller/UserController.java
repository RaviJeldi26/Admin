package com.Library.LibraryManagement.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

@RequestMapping("/user")
@Controller
public class UserController {

    @RequestMapping("/profile")
    public String userPage() {
        return "user-profile";
    }
}
