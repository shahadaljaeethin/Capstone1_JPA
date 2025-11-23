package com.example.Capstone1_JPA.Repository;

import com.example.Capstone1_JPA.Model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User,Integer> {
}
