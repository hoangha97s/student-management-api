package com.hoangha.studentapi.repository;

import com.hoangha.studentapi.model.Student;
import org.springframework.stereotype.Repository;

import java.util.*;
import java.util.concurrent.atomic.AtomicLong;

/**
 * Repository lưu trữ dữ liệu sinh viên trong bộ nhớ (in-memory).
 * Trong project thực tế sẽ thay bằng JPA + Database (MySQL/PostgreSQL).
 */
@Repository
public class StudentRepository {

    private final Map<Long, Student> storage = new LinkedHashMap<>();
    private final AtomicLong idCounter = new AtomicLong(0);

    public List<Student> findAll() {
        return new ArrayList<>(storage.values());
    }

    public Optional<Student> findById(Long id) {
        return Optional.ofNullable(storage.get(id));
    }

    public Student save(Student student) {
        if (student.getId() == null) {
            student.setId(idCounter.incrementAndGet());
        }
        storage.put(student.getId(), student);
        return student;
    }

    public boolean deleteById(Long id) {
        return storage.remove(id) != null;
    }

    public boolean existsById(Long id) {
        return storage.containsKey(id);
    }
}
