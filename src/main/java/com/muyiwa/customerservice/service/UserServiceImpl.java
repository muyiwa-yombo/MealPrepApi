package com.muyiwa.customerservice.service;


import com.muyiwa.customerservice.entity.User;
import com.muyiwa.customerservice.repository.UserRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@AllArgsConstructor
@Service
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;
    private final AIService aiService;
    @Transactional
    public User registerUser(User user) {

        user.setRecommendation(null);
        return userRepository.save(user);
    }

    public Optional<User> getUserById(Long id) {
        return userRepository.findById(id);
    }

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    @Transactional
    public User updateUser(Long id, User userDetails) {
        User existingUser = userRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("User not found with ID: " + id));
        existingUser.setAge(userDetails.getAge());
        existingUser.setNationality(userDetails.getNationality());
        existingUser.setAilments(userDetails.getAilments());

        return userRepository.save(existingUser);
    }
    @Transactional
    public void deleteUser(Long id) {
        if (!userRepository.existsById(id)) {
            throw new IllegalArgumentException("User not found with ID: " + id);
        }
        userRepository.deleteById(id);
    }

    @Override
    public User generateMealPlan(Long id) {
        User existingUser = userRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("User not found with ID: " ));

        String prompt = """
                Generate a 7-day meal plan (Breakfast, Lunch, Dinner) based on the user's profile.
                Ensure the plan is presented in a clear, easy-to-read tabular or list format (using markdown).
                
                User Profile Details:
                - Name: %s
                - Age: %s
                - Nationality: %s
                - Location: %s
                - Diet Type: %s
                - Health Ailments/Restrictions: %s
                - Preferences/Dislikes: %s
                
                Present the food suggestions only. only the food plan.
                """.formatted(
                existingUser.getName(),
                existingUser.getAge(),
                existingUser.getNationality(),
                existingUser.getLocation(), // Included location
                existingUser.getDiet(),     // Included diet
                existingUser.getAilments(),
                existingUser.getPreferences()
        );

        String chatRes = aiService.chat(prompt);

        existingUser.setRecommendation(chatRes);
        userRepository.save(existingUser);

        return existingUser;

    }
}
