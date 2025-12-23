package com.forenlf_stack.springsecuritydemo.repository;


import com.forenlf_stack.springsecuritydemo.entity.Role;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface RoleRepository extends JpaRepository<Role, Long> {
    List<Role> getRolesById(Long id);
}