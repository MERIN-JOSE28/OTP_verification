package com.example.flutterotpbackend.service;

import org.springframework.stereotype.Service;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;

@Service
public class OtpService {

    // Store OTP in memory (phone -> OTP)
    private final Map<String, String> otpStore = new HashMap<>();

    // Generate 6-digit OTP and store
    public String generateOtp(String phone) {
        String otp = String.format("%06d", new Random().nextInt(1000000));
        otpStore.put(phone, otp);
        System.out.println("OTP for " + phone + ": " + otp); // replace with SMS API in production
        return otp;
    }

    // Verify OTP
    public boolean verifyOtp(String phone, String otp) {
        if (otpStore.containsKey(phone) && otpStore.get(phone).equals(otp)) {
            otpStore.remove(phone);
            return true;
        }
        return false;
    }
}
