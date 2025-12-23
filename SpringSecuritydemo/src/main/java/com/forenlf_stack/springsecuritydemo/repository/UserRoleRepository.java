package com.forenlf_stack.springsecuritydemo.repository;

import com.forenlf_stack.springsecuritydemo.entity.UserRole;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface UserRoleRepository extends JpaRepository<UserRole, Long> {
    List<UserRole> findByUserId(Long userId);
}

