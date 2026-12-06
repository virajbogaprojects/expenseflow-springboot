package com.expense.expense_sharing.controller;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import com.expense.expense_sharing.entity.User;
import com.expense.expense_sharing.service.UserService;

@RestController
@RequestMapping("/users")
public class UserController {
    private final UserService userService;
    public UserController(UserService userService){ this.userService=userService; }
    @GetMapping 
    public List<User> getAll(){
    	return userService.getAllUsers(); 
    }
    @GetMapping("/{id}")
    public User getById(@PathVariable Integer id)
    { 
    	return userService.getUserById(id); 
    }
    @PostMapping 
    @ResponseStatus(HttpStatus.CREATED) 
    public User create(@RequestBody User user)
    { 
    	return userService.createUser(user);
    }
    @PutMapping("/{id}") 
    public User update(@PathVariable Integer id,@RequestBody User user)
    { 
    	return userService.updateUser(id,user); 
    }
    @DeleteMapping("/{id}") 
    @ResponseStatus(HttpStatus.NO_CONTENT) 
    public void delete(@PathVariable Integer id)
    { 
    	userService.deleteUser(id); 
    }
}
