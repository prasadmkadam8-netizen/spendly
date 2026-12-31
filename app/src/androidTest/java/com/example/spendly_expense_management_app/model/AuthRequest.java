package com.example.spendly_expense_management_app.model;

import java.util.HashMap;
import java.util.Map;

public class AuthRequest {

    private final String email;
    private final String password;
    private final Map<String, String> data;

    // Used for Login
    public AuthRequest(String email, String password) {
        this.email = email;
        this.password = password;
        this.data = null;
    }

    // Used for Sign Up (stores full_name in Supabase user_metadata)
    public AuthRequest(String email, String password, String fullName) {
        this.email = email;
        this.password = password;
        this.data = new HashMap<>();
        this.data.put("full_name", fullName);
    }
}