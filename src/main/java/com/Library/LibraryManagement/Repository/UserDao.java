////package com.Library.LibraryManagement.Repository;
////
////import com.Library.LibraryManagement.Model.User;
////import org.springframework.data.jpa.repository.JpaRepository;
////import org.springframework.stereotype.Repository;
////
////@Repository
////public interface UserDao extends JpaRepository<User, Long> {
////    User findByUsername(String username);
////}
//
//package com.Library.LibraryManagement.Repository;
//
//import org.springframework.data.jpa.repository.JpaRepository;
//import org.springframework.stereotype.Repository;
//import com.Library.LibraryManagement.Model.User;
//
//@Repository
//public interface UserDao extends JpaRepository<User, Long> {
//    User findByUsername(String username);
//}



package com.Library.LibraryManagement.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.Library.LibraryManagement.Model.User;

@Repository
public interface UserDao extends JpaRepository<User, Long> {
    User findByUsername(String username); // optional

}
