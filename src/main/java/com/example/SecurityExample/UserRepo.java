package com.example.SecurityExample;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepo extends JpaRepository<Users,Integer> {
     Users findByUsername(String username);

//    public UserDetails loadUserByUsername(String username);
}
