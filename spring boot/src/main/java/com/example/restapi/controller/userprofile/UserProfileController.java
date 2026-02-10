package com.example.restapi.controller.userprofile;

import com.example.restapi.model.userprofile.ApiResponse;
import com.example.restapi.model.userprofile.UserProfile;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/userprofiles")
public class UserProfileController {

    private List<UserProfile> userProfiles = new ArrayList<>();
    private Long nextId = 1L;

    public UserProfileController() {
        initializeSampleUserProfiles();
    }

    private void initializeSampleUserProfiles() {
        userProfiles.add(new UserProfile(nextId++, "john_doe", "john@example.com", "John Doe", 28, "USA", "Software developer passionate about coding", true));
        userProfiles.add(new UserProfile(nextId++, "jane_smith", "jane@example.com", "Jane Smith", 25, "Canada", "Data scientist and machine learning enthusiast", true));
        userProfiles.add(new UserProfile(nextId++, "mike_johnson", "mike@example.com", "Mike Johnson", 32, "UK", "Full-stack developer with 10 years experience", true));
        userProfiles.add(new UserProfile(nextId++, "sarah_williams", "sarah@example.com", "Sarah Williams", 29, "Australia", "DevOps engineer and cloud architect", false));
        userProfiles.add(new UserProfile(nextId++, "david_brown", "david@example.com", "David Brown", 35, "Germany", "Mobile app developer specializing in iOS", true));
        userProfiles.add(new UserProfile(nextId++, "emily_davis", "emily@example.com", "Emily Davis", 27, "France", "UI/UX designer with creative mindset", true));
        userProfiles.add(new UserProfile(nextId++, "alex_miller", "alex@example.com", "Alex Miller", 31, "Japan", "Backend engineer and database expert", false));
        userProfiles.add(new UserProfile(nextId++, "lisa_anderson", "lisa@example.com", "Lisa Anderson", 26, "Brazil", "Frontend developer and React specialist", true));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<UserProfile>>> getAllUserProfiles() {
        return ResponseEntity.ok(ApiResponse.success("User profiles retrieved successfully", userProfiles));
    }

    @GetMapping("/{userId}")
    public ResponseEntity<ApiResponse<UserProfile>> getUserProfileById(@PathVariable Long userId) {
        Optional<UserProfile> userProfile = userProfiles.stream()
                .filter(user -> user.getUserId().equals(userId))
                .findFirst();
        
        if (userProfile.isPresent()) {
            return ResponseEntity.ok(ApiResponse.success("User profile found", userProfile.get()));
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(ApiResponse.error("User profile not found"));
        }
    }

    @GetMapping("/search/username/{username}")
    public ResponseEntity<ApiResponse<List<UserProfile>>> searchByUsername(@PathVariable String username) {
        List<UserProfile> foundUsers = userProfiles.stream()
                .filter(user -> user.getUsername().toLowerCase().contains(username.toLowerCase()))
                .collect(Collectors.toList());
        
        return ResponseEntity.ok(ApiResponse.success("Users found by username", foundUsers));
    }

    @GetMapping("/search/country/{country}")
    public ResponseEntity<ApiResponse<List<UserProfile>>> searchByCountry(@PathVariable String country) {
        List<UserProfile> foundUsers = userProfiles.stream()
                .filter(user -> user.getCountry().equalsIgnoreCase(country))
                .collect(Collectors.toList());
        
        return ResponseEntity.ok(ApiResponse.success("Users found by country", foundUsers));
    }

    @GetMapping("/search/age-range")
    public ResponseEntity<ApiResponse<List<UserProfile>>> searchByAgeRange(
            @RequestParam int minAge, 
            @RequestParam int maxAge) {
        List<UserProfile> foundUsers = userProfiles.stream()
                .filter(user -> user.getAge() >= minAge && user.getAge() <= maxAge)
                .collect(Collectors.toList());
        
        return ResponseEntity.ok(ApiResponse.success("Users found in age range", foundUsers));
    }

    @GetMapping("/active")
    public ResponseEntity<ApiResponse<List<UserProfile>>> getActiveUserProfiles(@RequestParam(required = false) Boolean active) {
        List<UserProfile> filteredUsers;
        
        if (active != null) {
            filteredUsers = userProfiles.stream()
                    .filter(user -> user.isActive() == active)
                    .collect(Collectors.toList());
        } else {
            filteredUsers = userProfiles.stream()
                    .filter(UserProfile::isActive)
                    .collect(Collectors.toList());
        }
        
        return ResponseEntity.ok(ApiResponse.success("Active user profiles retrieved", filteredUsers));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<UserProfile>> createUserProfile(@RequestBody UserProfile userProfile) {
        userProfile.setUserId(nextId++);
        userProfiles.add(userProfile);
        return new ResponseEntity<>(
                ApiResponse.success("User profile created successfully", userProfile), 
                HttpStatus.CREATED);
    }

    @PutMapping("/{userId}")
    public ResponseEntity<ApiResponse<UserProfile>> updateUserProfile(
            @PathVariable Long userId, 
            @RequestBody UserProfile updatedProfile) {
        Optional<UserProfile> existingProfile = userProfiles.stream()
                .filter(user -> user.getUserId().equals(userId))
                .findFirst();
        
        if (existingProfile.isPresent()) {
            UserProfile profile = existingProfile.get();
            profile.setUsername(updatedProfile.getUsername());
            profile.setEmail(updatedProfile.getEmail());
            profile.setFullName(updatedProfile.getFullName());
            profile.setAge(updatedProfile.getAge());
            profile.setCountry(updatedProfile.getCountry());
            profile.setBio(updatedProfile.getBio());
            profile.setActive(updatedProfile.isActive());
            
            return ResponseEntity.ok(ApiResponse.success("User profile updated successfully", profile));
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(ApiResponse.error("User profile not found"));
        }
    }

    @PatchMapping("/{userId}/activate")
    public ResponseEntity<ApiResponse<UserProfile>> activateUserProfile(@PathVariable Long userId) {
        Optional<UserProfile> existingProfile = userProfiles.stream()
                .filter(user -> user.getUserId().equals(userId))
                .findFirst();
        
        if (existingProfile.isPresent()) {
            UserProfile profile = existingProfile.get();
            profile.setActive(true);
            return ResponseEntity.ok(ApiResponse.success("User profile activated successfully", profile));
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(ApiResponse.error("User profile not found"));
        }
    }

    @PatchMapping("/{userId}/deactivate")
    public ResponseEntity<ApiResponse<UserProfile>> deactivateUserProfile(@PathVariable Long userId) {
        Optional<UserProfile> existingProfile = userProfiles.stream()
                .filter(user -> user.getUserId().equals(userId))
                .findFirst();
        
        if (existingProfile.isPresent()) {
            UserProfile profile = existingProfile.get();
            profile.setActive(false);
            return ResponseEntity.ok(ApiResponse.success("User profile deactivated successfully", profile));
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(ApiResponse.error("User profile not found"));
        }
    }

    @DeleteMapping("/{userId}")
    public ResponseEntity<ApiResponse<Void>> deleteUserProfile(@PathVariable Long userId) {
        boolean removed = userProfiles.removeIf(user -> user.getUserId().equals(userId));
        
        if (removed) {
            return ResponseEntity.ok(ApiResponse.success("User profile deleted successfully", null));
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(ApiResponse.error("User profile not found"));
        }
    }
}
