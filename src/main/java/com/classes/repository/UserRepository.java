package com.classes.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.classes.entity.User;

public interface UserRepository extends JpaRepository <User, Long>{

    


}
