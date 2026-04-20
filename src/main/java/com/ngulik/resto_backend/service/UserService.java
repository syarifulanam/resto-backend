package com.ngulik.resto_backend.service;

import com.ngulik.resto_backend.dto.UserDto;
import com.ngulik.resto_backend.entity.User;
import com.ngulik.resto_backend.enums.UserRole;
import com.ngulik.resto_backend.enums.UserStatus;
import com.ngulik.resto_backend.mapper.UserMapper;
import com.ngulik.resto_backend.repository.UserRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final UserMapper userMapper;

    @Transactional
    public User registerUser(UserDto userDto) {
        User user = userMapper.toEntity(userDto);
        user.setPassword(passwordEncoder.encode(userDto.getPassword()));
        user.setRole(UserRole.CASHIER); // default role for registration
        user.setStatus(UserStatus.INACTIVE); // default status
        return userRepository.save(user);
    }
}
