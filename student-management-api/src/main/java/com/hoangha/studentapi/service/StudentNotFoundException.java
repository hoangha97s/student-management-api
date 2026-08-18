package com.hoangha.studentapi.service;

public class StudentNotFoundException extends RuntimeException {

    public StudentNotFoundException(Long id) {
        super("Không tìm thấy sinh viên với id = " + id);
    }
}
