package com.baitapRestful.demobaitaprestful.service;

import com.baitapRestful.demobaitaprestful.entity.Student;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class StudentService {
    private Map<Integer, Student> students = new HashMap<>();

    public Student addStudent(Student student) {
        students.put(student.getId(), student);
        return student;
    }
    public Student getStudentById(int id) {
        return students.get(id);
    }
}
