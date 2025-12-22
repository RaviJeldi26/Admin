package com.Library.LibraryManagement.Repository;

import com.Library.LibraryManagement.Model.Role;
import com.Library.LibraryManagement.Model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RoleRepository  extends JpaRepository<Role, Long> {
    public Role findByName(String roleAdmin);


}
