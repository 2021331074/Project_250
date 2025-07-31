package com.example.qms.controllers;

import com.example.qms.dto.request.AdminRegistrationRequest;
import com.example.qms.dto.request.AdminUpdateRequest;
import com.example.qms.dto.request.TeacherRegistrationRequest;
import com.example.qms.payload.response.MessageResponse;
import com.example.qms.services.RegistrationService;
import com.example.qms.services.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class RegistrationController {

    private final RegistrationService registrationService;

    @PostMapping("/signup/teacher")
    public ResponseEntity<?> registerTeacher(@Valid @RequestBody TeacherRegistrationRequest signupRequest) {
        try {
            registrationService.registerTeacher(signupRequest);
            return ResponseEntity.ok(new MessageResponse("Teacher registered successfully!"));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(new MessageResponse(e.getMessage()));
        }
    }

    @PostMapping("/signup/admin")
    @PreAuthorize("hasAuthority('CREATE_ADMIN_BY_SUPER_ADMIN_ONLY')")
    public ResponseEntity<?> registerAdmin(@Valid @RequestBody AdminRegistrationRequest signupRequest) {
        try {
            registrationService.registerAdmin(signupRequest);
            return ResponseEntity.ok(new MessageResponse("Admin registered successfully!"));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(new MessageResponse(e.getMessage()));
        }
    }

    // New endpoint for updating an admin
    @PutMapping("/admin/{adminId}")
    @PreAuthorize("hasAuthority('CREATE_ADMIN_BY_SUPER_ADMIN_ONLY')") // Adjust authority as needed
    public ResponseEntity<?> updateAdmin(@PathVariable Long adminId, @Valid @RequestBody AdminUpdateRequest updateRequest) {
        try {
            registrationService.updateAdmin(adminId, updateRequest);
            return ResponseEntity.ok(new MessageResponse("Admin updated successfully!"));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(new MessageResponse(e.getMessage()));
        }
    }

    // New endpoint for deleting an admin
    @DeleteMapping("/admin/{adminId}")
    @PreAuthorize("hasAuthority('CREATE_ADMIN_BY_SUPER_ADMIN_ONLY')") // Adjust authority as needed
    public ResponseEntity<?> deleteAdmin(@PathVariable Long adminId) {
        try {
            registrationService.deleteAdmin(adminId);
            return ResponseEntity.ok(new MessageResponse("Admin deleted successfully!"));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(new MessageResponse(e.getMessage()));
        }
    }
}