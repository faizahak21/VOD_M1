package com.services;

import com.dtos.UserDto;
import java.util.List;

public interface UserService {
    UserDto create(UserDto dto);
    List<UserDto> findAll();
    UserDto findById(Long id);
    boolean delete(Long id);
}