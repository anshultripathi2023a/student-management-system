package com.sms.service;

import com.sms.model.Student;
import java.util.*;

public class StudentServiceImpl implements StudentService {

    private Map<Integer, Student> studentMap = new HashMap<>();

    @Override
    public void addStudent(Student student) {
        studentMap.put(student.getId(), student);
    }

    @Override
    public List<Student> getAllStudents() {
        return new ArrayList<>(studentMap.values());
    }

    @Override
    public Student getStudentById(int id) {
        return studentMap.get(id);
    }

    @Override
    public void updateStudent(int id, String name, double marks) {
        Student s = studentMap.get(id);
        if (s != null) {
            s.setName(name);
            s.setMarks(marks);
        }
    }

    @Override
    public void deleteStudent(int id) {
        studentMap.remove(id);
    }
}
