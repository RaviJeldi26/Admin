package com.Library.LibraryManagement.Model;//package com.Library.LibraryManagement.Model;
//
//import jakarta.persistence.Entity;
//
//import java.util.List;
//@Entity
//public class User {
////
//    private String username;
//    private String password;
//    private boolean enabled;
//    private List<Role> roles;   // <- Make sure this exists
//
//    // getters & setters
//    public String getUsername() { return username; }
//    public void setUsername(String username) { this.username = username; }
//
//    public String getPassword() { return password; }
//    public void setPassword(String password) { this.password = password; }
//
//    public boolean isEnabled() { return enabled; }
//    public void setEnabled(boolean enabled) { this.enabled = enabled; }
//
//    public List<Role> getRoles() { return roles; }   // <- getter for roles
//    public void setRoles(List<Role> roles) { this.roles = roles; } // setter
//}


import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "app_user")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)  // auto-increment ID
    private Long id;

    private String username;
    private String password;
    private boolean enabled;

    @ManyToMany  // assuming many-to-many relation with roles
    @JoinTable(
            name = "user_roles",
            joinColumns = @JoinColumn(name = "user_id"),
            inverseJoinColumns = @JoinColumn(name = "role_id")
    )
    private List<Role> roles;

    // getters & setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public boolean isEnabled() { return enabled; }
    public void setEnabled(boolean enabled) { this.enabled = enabled; }

    public List<Role> getRoles() { return roles; }
    public void setRoles(List<Role> roles) { this.roles = roles; }
}
