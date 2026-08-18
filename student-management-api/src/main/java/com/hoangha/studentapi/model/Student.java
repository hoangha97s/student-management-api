package com.hoangha.studentapi.model;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;

public class Student {

    private Long id;

    @NotBlank(message = "Họ tên không được để trống")
    private String fullName;

    @Email(message = "Email không hợp lệ")
    private String email;

    @NotBlank(message = "Chuyên ngành không được để trống")
    private String major;

    @DecimalMin(value = "0.0", message = "GPA phải từ 0.0 trở lên")
    @DecimalMax(value = "10.0", message = "GPA phải nhỏ hơn hoặc bằng 10.0")
    private double gpa;

    public Student() {
    }

    public Student(Long id, String fullName, String email, String major, double gpa) {
        this.id = id;
        this.fullName = fullName;
        this.email = email;
        this.major = major;
        this.gpa = gpa;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getMajor() {
        return major;
    }

    public void setMajor(String major) {
        this.major = major;
    }

    public double getGpa() {
        return gpa;
    }

    public void setGpa(double gpa) {
        this.gpa = gpa;
    }
}
