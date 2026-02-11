package com.example.userprofile.controller;

import com.example.userprofile.model.ApiResponse;
import com.example.userprofile.model.UserProfile;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/users")
public class UserProfileController {

    private List<UserProfile> userProfiles = new ArrayList<>();
    private Long nextId = 1L;

    public UserProfileController() {
        // Initialize sample data
        userProfiles.add(new UserProfile(nextId++, "johndoe", "john@example.com", "John Doe", 30, "USA",
                "Java Developer", true));
        userProfiles.add(new UserProfile(nextId++, "janedoe", "jane@example.com", "Jane Doe", 25, "UK",
                "Spring Boot Expert", true));
        userProfiles.add(new UserProfile(nextId++, "bobsmith", "bob@example.com", "Bob Smith", 40, "Canada",
                "Full Stack Dev", false));
    }

    // Create User
    @PostMapping
    public ApiResponse<UserProfile> createUser(@RequestBody UserProfile userProfile) {
        userProfile.setUserId(nextId++);
        userProfiles.add(userProfile);
        return new ApiResponse<>(true, "User profile created successfully", userProfile);
    }

    // Get All Users
    @GetMapping
    public ApiResponse<List<UserProfile>> getAllUsers() {
        return new ApiResponse<>(true, "Retrieved all users", userProfiles);
    }

    // Get User by ID
    @GetMapping("/{id}")
    public ApiResponse<UserProfile> getUserById(@PathVariable Long id) {
        Optional<UserProfile> user = userProfiles.stream()
                .filter(u -> u.getUserId().equals(id))
                .findFirst();

        return user.map(userProfile -> new ApiResponse<>(true, "User found", userProfile))
                .orElseGet(() -> new ApiResponse<>(false, "User not found", null));
    }

    // Update User
    @PutMapping("/{id}")
    public ApiResponse<UserProfile> updateUser(@PathVariable Long id, @RequestBody UserProfile updatedUser) {
        for (int i = 0; i < userProfiles.size(); i++) {
            if (userProfiles.get(i).getUserId().equals(id)) {
                updatedUser.setUserId(id);
                userProfiles.set(i, updatedUser);
                return new ApiResponse<>(true, "User profile updated successfully", updatedUser);
            }
        }
        return new ApiResponse<>(false, "User not found for update", null);
    }

    // Delete User
    @DeleteMapping("/{id}")
    public ApiResponse<Boolean> deleteUser(@PathVariable Long id) {
        boolean removed = userProfiles.removeIf(u -> u.getUserId().equals(id));
        if (removed) {
            return new ApiResponse<>(true, "User profile deleted successfully", true);
        } else {
            return new ApiResponse<>(false, "User not found for deletion", false);
        }
    }

    // Search by username, country, or age range
    @GetMapping("/search")
    public ApiResponse<List<UserProfile>> searchUsers(
            @RequestParam(required = false) String username,
            @RequestParam(required = false) String country,
            @RequestParam(required = false) Integer minAge,
            @RequestParam(required = false) Integer maxAge) {

        List<UserProfile> results = userProfiles.stream()
                .filter(u -> (username == null || u.getUsername().toLowerCase().contains(username.toLowerCase())))
                .filter(u -> (country == null || u.getCountry().equalsIgnoreCase(country)))
                .filter(u -> (minAge == null || u.getAge() >= minAge))
                .filter(u -> (maxAge == null || u.getAge() <= maxAge))
                .collect(Collectors.toList());

        return new ApiResponse<>(true, "Search results", results);
    }

    // Activate User
    @PatchMapping("/{id}/activate")
    public ApiResponse<UserProfile> activateUser(@PathVariable Long id) {
        return changeUserStatus(id, true);
    }

    // Deactivate User
    @PatchMapping("/{id}/deactivate")
    public ApiResponse<UserProfile> deactivateUser(@PathVariable Long id) {
        return changeUserStatus(id, false);
    }

    private ApiResponse<UserProfile> changeUserStatus(Long id, boolean status) {
        for (UserProfile user : userProfiles) {
            if (user.getUserId().equals(id)) {
                user.setActive(status);
                String statusMsg = status ? "activated" : "deactivated";
                return new ApiResponse<>(true, "User profile " + statusMsg + " successfully", user);
            }
        }
        return new ApiResponse<>(false, "User not found", null);
    }
}
