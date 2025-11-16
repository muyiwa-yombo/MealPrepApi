package com.muyiwa.customerservice.service;



import com.muyiwa.customerservice.entity.User;

import java.util.List;
import java.util.Optional;

public interface UserService {

    User registerUser(User user);
    Optional<User> getUserById(Long id);
    List<User> getAllUsers();
    User updateUser(Long id, User userDetails);
    void deleteUser(Long id);
    User generateMealPlan(Long id);
}
