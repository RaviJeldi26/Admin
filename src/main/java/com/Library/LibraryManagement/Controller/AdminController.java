package com.Library.LibraryManagement.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

@RequestMapping("/admin")
@Controller
public class AdminController {

    @RequestMapping("/dashboard")
    public String adminPage() {
        return "admin-dashboard";
    }
}

