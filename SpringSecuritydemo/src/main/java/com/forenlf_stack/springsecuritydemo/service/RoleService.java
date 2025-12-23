package com.forenlf_stack.springsecuritydemo.service;

import com.forenlf_stack.springsecuritydemo.entity.Role;
import org.springframework.lang.NonNull;

import java.util.List;

public interface RoleService {
    List<Role> getRoles(@NonNull Long userId);
}