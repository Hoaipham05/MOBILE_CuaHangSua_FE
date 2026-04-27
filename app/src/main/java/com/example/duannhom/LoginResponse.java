package com.example.duannhom;

import com.google.gson.annotations.SerializedName;

public class LoginResponse {
    @SerializedName("status")
    private String status;
    @SerializedName("message")
    private String message;
    @SerializedName("user")
    private User user;

    public String getStatus() { return status; }
    public String getMessage() { return message; }
    public User getUser() { return user; }

    public static class User {
        @SerializedName("id")
        private int id;
        @SerializedName("ho_ten")
        private String fullName;
        @SerializedName("so_dien_thoai")
        private String phone;

        public String getFullName() { return fullName; }
    }
}