package com.social.springRush.social_media.Controller;

import UserDto.UserRequestDto;
import UserDto.UserResponseDto;
import com.social.springRush.social_media.Entity.User;
import com.social.springRush.social_media.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RequestMapping("/users")
@RestController
public class UserController {

    @Autowired
    UserService userService;

    @PostMapping("/")
    public User createUser(@RequestBody UserRequestDto userRequestDto){
      return  userService.createUser(userRequestDto);

    }
    @GetMapping("/{id}")
    public String getUserById(@PathVariable Long id){
        return userService.getUserById(id);
    }
    @PutMapping("/{id}")
    public String update(@PathVariable Long id,@RequestBody UserRequestDto userRequestDto){
        return userService.updateUser(id,userRequestDto);
    }
}
