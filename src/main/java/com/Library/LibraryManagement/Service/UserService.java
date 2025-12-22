//package com.Library.LibraryManagement.Service;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Service;
//import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
//import java.util.Collections;
//
//
//import com.Library.LibraryManagement.Model.User;
//import com.Library.LibraryManagement.Repository.UserDao;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Service;
//import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
//import com.Library.LibraryManagement.Model.Role;
//import java.util.Collections;
//
//
//import org.springframework.stereotype.Service;
//
//@Service
//public class UserService {
//
//    @Autowired
//    private UserDao userDao;
//
//    public void registerUser(User user) {
//        // Create default role for a new user
//        Role role = new Role();
//        role.setname("ROLE_USER");  // Default role
//
//        // Assign role to user
//        user.setRoles(Collections.singletonList(role));
//
//        // Save user to database
//        userDao.save(user);
//    }
//}


package com.Library.LibraryManagement.Service;

import com.Library.LibraryManagement.Model.Role;
import com.Library.LibraryManagement.Model.User;
import com.Library.LibraryManagement.Repository.UserDao;
import com.Library.LibraryManagement.Repository.RoleRepository; // we'll need this

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Collections;

@Service
public class UserService {

    @Autowired
    private UserDao userDao;

    @Autowired
    private RoleRepository roleRepository; // repository to fetch roles from DB

    @Autowired
    private PasswordEncoder passwordEncoder; // to encode passwords

    public void registerUser(User user, boolean isAdmin) {
        // Encode the password
        user.setPassword(passwordEncoder.encode(user.getPassword()));

        // Enable the user
        user.setEnabled(true);

        // Assign role based on isAdmin flag
        Role role;
        if (isAdmin) {
            role = roleRepository.findByName("ROLE_ADMIN");
        } else {
            role = roleRepository.findByName("ROLE_USER");
        }

        // Add role to user
        user.setRoles(Collections.singletonList(role));

        // Save user
        userDao.save(user);
    }
}
