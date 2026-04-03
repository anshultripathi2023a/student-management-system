package com.sms.service;

import com.sms.model.Student;
import java.util.List;

public interface StudentService {
    void addStudent(Student student);
    List<Student> getAllStudents();
    Student getStudentById(int id);
    void updateStudent(int id, String name, double marks);
    void deleteStudent(int id);
}
