package com.forenlf_stack.springsecuritydemo.service;

import com.forenlf_stack.springsecuritydemo.entity.Permission;
import org.springframework.lang.NonNull;

import java.util.List;

public interface PermissionService {
    List<Permission> getPermissions(@NonNull Long roleId);
}