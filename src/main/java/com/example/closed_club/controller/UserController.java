package com.example.closed_club.controller;

import com.example.closed_club.dto.UserDto;
import com.example.closed_club.service.UserService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {

  private final UserService userService;

  public UserController(UserService userService) {
    this.userService = userService;
  }

  @PostMapping
  public UserDto createUser(@Valid @RequestBody UserDto request){
    return userService.createUser(request.fullName());
  }

  @GetMapping
  public List<UserDto> getAllUsers() {
    return userService.getAllUsers();
  }

  @GetMapping("/{id}")
  public UserDto getUserById(@PathVariable Integer id) {
    return userService.getUserById(id);
  }

  @PutMapping("/{id}")
  public UserDto updateUser(
      @PathVariable Integer id,
      @Valid @RequestBody UserDto request
  ) {
    return userService.updateUser(id, request.fullName());
  }

  @DeleteMapping("/{id}")
  public void deleteUser(@PathVariable Integer id) {
    userService.deleteUser(id);
  }

}
