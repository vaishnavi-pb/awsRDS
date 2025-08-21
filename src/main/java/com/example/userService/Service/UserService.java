package com.example.userService.Service;

import com.example.userService.CustomException.UserNotFoundException;
import com.example.userService.DTO.UserDTO;
import com.example.userService.Entity.User;
import com.example.userService.Repo.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class UserService {

    @Autowired
    UserRepository userRepo;

    public Object createUser(UserDTO userDTO) {
        try {
            User user = new User();
            user.setName(userDTO.getName());
            user.setEmail(userDTO.getEmail());
            user.setAge(userDTO.getAge());
            userRepo.save(user);
            return "User Created";
        }
        catch (UserNotFoundException ex)
        {
            throw new UserNotFoundException("User Not Saved",userDTO.getName());

        }

    }

    public List<UserDTO> getUserAbove() {
        List<UserDTO> newDto=new ArrayList<>();
        List<User> allUserDto=userRepo.findAll();
        for (User user:allUserDto)
        {
            if(user.getAge()>18)
            {
                UserDTO dto=new UserDTO(user.getName(),user.getEmail(),user.getAge());
                newDto.add(dto);
            }
        }
            return newDto;
    }
}
