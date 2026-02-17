package com.example.flutterotpbackend.controller;

import com.example.flutterotpbackend.service.OtpService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*") // Allow Flutter frontend requests
public class OtpController {

    @Autowired
    private OtpService otpService;

    // Send OTP
    @PostMapping("/sendOtp")
    public Map<String, String> sendOtp(@RequestBody Map<String, String> request) {
        String phone = request.get("phone");
        otpService.generateOtp(phone);

        Map<String, String> response = new HashMap<>();
        response.put("status", "success");
        response.put("message", "OTP sent successfully");
        return response;
    }

    // Verify OTP
    @PostMapping("/verifyOtp")
    public Map<String, String> verifyOtp(@RequestBody Map<String, String> request) {
        String phone = request.get("phone");
        String otp = request.get("otp");

        Map<String, String> response = new HashMap<>();
        if (otpService.verifyOtp(phone, otp)) {
            response.put("status", "success");
            response.put("message", "OTP verified successfully!");
        } else {
            response.put("status", "failed");
            response.put("message", "Invalid OTP");
        }
        return response;
    }
}
