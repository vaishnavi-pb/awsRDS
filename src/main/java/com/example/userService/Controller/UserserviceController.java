package com.example.userService.Controller;

import com.example.userService.DTO.UserDTO;
import com.example.userService.Service.UserService;
import jakarta.persistence.GeneratedValue;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/user")
public class UserserviceController {

    @Autowired
    UserService userService;
    @PostMapping("/createUser")
    public ResponseEntity<?> saveUser(@Validated @RequestBody UserDTO userDTO)
    {
            return ResponseEntity.ok(userService.createUser(userDTO));
    }

    @GetMapping("/getUserAbove18")
    public ResponseEntity<List<UserDTO>> getUsers()
    {
        return ResponseEntity.ok(userService.getUserAbove());
    }

    @GetMapping("/home")
    public String home(){
        return "Welcome Vaishhhh";
    }

    @GetMapping("/Git")
    public String Git(){
        return "Welcome Vaishhhh to Git ";
    }

    @GetMapping("/Automate")
    public String Automate(){
        return "Welcome Vaishnavi this is a automate message after deploying jenkin!!! ";
    }

}
