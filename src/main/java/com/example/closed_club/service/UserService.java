package com.example.closed_club.service;

import com.example.closed_club.dto.UserDto;
import com.example.closed_club.entity.User;
import com.example.closed_club.exception.UserNotFoundException;
import com.example.closed_club.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

  private final UserRepository userRepository;

  public UserService(UserRepository userRepository) {
    this.userRepository = userRepository;
  }

  public UserDto createUser(String fullName) {
    User user = new User();
    user.setFullName(fullName);
    User savedUser = userRepository.save(user);
    return convertToDto(savedUser);
  }

  public UserDto getUserById(Integer id) {
    return convertToDto(findUserById(id));
  }

  private User findUserById(Integer id) {
    return userRepository.findById(id)
        .orElseThrow(() -> new UserNotFoundException(
            "Нет пользователя с таким id: " + id
        ));
  }

  public List<UserDto> getAllUsers(){
    return userRepository.findAll()
        .stream()
        .map(this::convertToDto)
        .toList();
  }

  public UserDto updateUser(Integer id, String fullName) {
    User user = findUserById(id);
    user.setFullName(fullName);

    User updatedUser = userRepository.save(user);

    return convertToDto(updatedUser);
  }

  public void deleteUser(Integer id) {
    User user = findUserById(id);
    userRepository.delete(user);
  }

  private UserDto convertToDto(User user) {
    return new UserDto(user.getId(), user.getFullName());
  }
}
