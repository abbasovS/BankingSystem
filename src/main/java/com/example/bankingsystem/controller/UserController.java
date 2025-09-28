package com.example.bankingsystem.controller;

import com.example.bankingsystem.dto.UserRequest;
import com.example.bankingsystem.dto.UserResponse;
import com.example.bankingsystem.service.concrete.UserService;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

import static lombok.AccessLevel.*;
import static org.springframework.http.HttpStatus.*;

@RestController
@RequestMapping("v1/users")
@RequiredArgsConstructor
@FieldDefaults(level = PRIVATE,makeFinal = true)
public class UserController {
   UserService userService;


    @PostMapping("/create")
@ResponseStatus (CREATED)
   public UserResponse createUser( @RequestBody UserRequest request){

       return userService.createUser(request);
   }

@GetMapping("/getAll")
@ResponseStatus(OK)
    public List<UserResponse> getAllUsers(){
       return userService.getAllUsers();
}

@GetMapping("{id}")
@ResponseStatus(OK)
public UserResponse getUserById(@PathVariable Long id){
       return userService.getUserById(id);
}
@PutMapping("/uptade/{id}")
@ResponseStatus(CREATED)
    public UserResponse updateUser(@PathVariable Long id, @RequestBody UserRequest request){
       return userService.updateUser(id, request);
}
@DeleteMapping("/delete/{id}")
@ResponseStatus(NO_CONTENT)
public void deleteUser(@PathVariable Long id){
       userService.deleteUser(id);
}

}
