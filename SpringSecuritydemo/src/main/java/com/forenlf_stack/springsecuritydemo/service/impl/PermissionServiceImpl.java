package com.forenlf_stack.springsecuritydemo.service.impl;


import com.forenlf_stack.springsecuritydemo.entity.Permission;
import com.forenlf_stack.springsecuritydemo.repository.PermissionRepository;
import com.forenlf_stack.springsecuritydemo.service.PermissionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PermissionServiceImpl implements PermissionService {
    @Autowired
    private PermissionRepository permissionRepository;

    @Override
    public List<Permission> getPermissions(Long roleId) {
        return permissionRepository.getPermissionsById(roleId);
    }
}