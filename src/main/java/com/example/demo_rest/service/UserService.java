package com.example.demo_rest.service;

import com.example.demo_rest.dto.CreateUserDto;
import com.example.demo_rest.dto.UpdateUserDto;
import com.example.demo_rest.dto.UserDto;
import com.example.demo_rest.exception.UserNotFoundException;
import com.example.demo_rest.model.User;
import com.example.demo_rest.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public List<UserDto> getAllUsers() {
        return userRepository.findAll().stream()
                .map(this::convertToDto)
                .toList();
    }

    public UserDto getUserById(Long id) {
        User user = userRepository.findById(id).orElseThrow(() -> new UserNotFoundException(
                        "User with id " + id + " not found"));
        return convertToDto(user);
    }

    public UserDto create(CreateUserDto dto) {
        User user = new User(dto.getName(), dto.getEmail());
        return convertToDto(userRepository.save(user));
    }

    public UserDto update(Long id, UpdateUserDto dto) {
        User user = userRepository.findById(id).orElseThrow(() -> new UserNotFoundException(
                        "User with id " + id + " not found"));
        user.setName(dto.getName());
        user.setEmail(dto.getEmail());
        return convertToDto(userRepository.save(user));
    }

    public UserDto patch(Long id, UpdateUserDto dto) {
        User user = userRepository.findById(id).orElseThrow(() -> new UserNotFoundException(
                        "User with id " + id + " not found"));
        if (dto.getName() != null) {
            user.setName(dto.getName());
        }
        if (dto.getEmail() != null) {
            user.setEmail(dto.getEmail());
        }
        return convertToDto(userRepository.save(user));
    }

    public void delete(Long id) {
        if (!userRepository.existsById(id)) {
            throw new UserNotFoundException("User with id " + id + " not found");
        }
        userRepository.deleteById(id);
    }

    private UserDto convertToDto(User user) {
        return new UserDto(user.getId(), user.getName(), user.getEmail());
    }
}
