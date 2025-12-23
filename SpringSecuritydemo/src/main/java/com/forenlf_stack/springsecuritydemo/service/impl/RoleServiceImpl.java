package com.forenlf_stack.springsecuritydemo.service.impl;


import com.forenlf_stack.springsecuritydemo.entity.Role;
import com.forenlf_stack.springsecuritydemo.repository.RoleRepository;
import com.forenlf_stack.springsecuritydemo.service.RoleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.lang.NonNull;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RoleServiceImpl implements RoleService {
    @Autowired
    private RoleRepository roleRepository;

    @Override
    public List<Role> getRoles(@NonNull Long userId) {
        return roleRepository.getRolesById(userId);
    }
}