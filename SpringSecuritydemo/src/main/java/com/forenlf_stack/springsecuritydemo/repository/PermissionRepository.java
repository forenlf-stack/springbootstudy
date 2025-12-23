package com.forenlf_stack.springsecuritydemo.repository;

import com.forenlf_stack.springsecuritydemo.entity.Permission;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PermissionRepository extends JpaRepository<Permission, Long> {
    List<Permission> getPermissionsById(Long id);
}
