package com.expense.expense_sharing.service;

import java.util.List;
import org.springframework.stereotype.Service;
import com.expense.expense_sharing.entity.User;
import com.expense.expense_sharing.exception.ResourceNotFoundException;
import com.expense.expense_sharing.repository.UserRepository;

@Service
public class UserService {
    private final UserRepository userRepository;
    public UserService(UserRepository userRepository){
    	this.userRepository=userRepository; 
    }
    public List<User> getAllUsers(){
    	return userRepository.findAll(); 
    }
    public User getUserById(Integer id)
    { 
    	return userRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("User not found: " + id));
    }
    public User createUser(User user){ user.setUserId(null); return userRepository.save(user); }
    public User updateUser(Integer id, User input){
        User user=getUserById(id);
        user.setName(input.getName()); user.setEmail(input.getEmail()); user.setPhone(input.getPhone());
        return userRepository.save(user);
    }
    public void deleteUser(Integer id){ userRepository.delete(getUserById(id)); }
}
