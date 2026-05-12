package com.social.springRush.social_media.Service;

import UserDto.UserRequestDto;
import UserDto.UserResponseDto;
import com.social.springRush.social_media.Entity.User;
import com.social.springRush.social_media.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    UserRepository userRepository;

    public User convertToUser(UserRequestDto userRequestDto){
        User user=new User();
        user.setFullName(userRequestDto.getFullName());
        user.setEmail(userRequestDto.getEmail());
        user.setBio(userRequestDto.getBio());
        return user;
    }
    public UserResponseDto convertToUserResponse(User user){
        UserResponseDto userResponseDto=new UserResponseDto();
        userResponseDto.setId(user.getId());
        userResponseDto.setFullName(user.getFullName());
        userResponseDto.setEmail(user.getEmail());
        userResponseDto.setBio(user.getBio());
        return userResponseDto;
    }
  public  User createUser(UserRequestDto userRequestDto){
        User user=convertToUser(userRequestDto);
        userRepository.save(user);
        return user;
    }
 public   String getUserById(Long id){
        User user=userRepository.findById(id).orElse(null);
        if(user.equals(null)){
            return "user not found";
        }
        UserResponseDto userResponseDto=convertToUserResponse(user);
        return userResponseDto.toString() ;
    }
 public   String updateUser(Long id,UserRequestDto userRequestDto){
        User user=userRepository.findById(id).orElse(null);
        if(user.equals(null)){
            return "user not found";
        }
        User user1=convertToUser(userRequestDto);
        user.setFullName(user1.getFullName());
        user.setEmail(user1.getEmail());
        user.setBio(user1.getBio());
        userRepository.save(user);
        return "user updated successfully";
    }

}
