package com.Library.LibraryManagement.Model;
//
//import jakarta.persistence.Entity;
//
//@Entity
//public class Role {
//    //private String Name;
//    private String name;
//
//    public void setname(String name) { this.name = name; }
//    public String getname() {
//        return name;
//    }
//}
//

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Role {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;  // e.g., "ROLE_ADMIN", "ROLE_USER"

    // getters & setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
}
