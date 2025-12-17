package com.maanisha.workspace.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.maanisha.workspace.model.User;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
} 