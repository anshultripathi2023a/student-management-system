package com.sms;

import com.sms.model.Student;
import com.sms.service.*;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class StudentServiceTest {

    StudentService service = new StudentServiceImpl();

    @Test
    void testAddStudent() {
        service.addStudent(new Student(1, "Anshul", 90));
        assertEquals(1, service.getAllStudents().size());
    }

    @Test
    void testUpdateStudent() {
        service.addStudent(new Student(2, "Test", 50));
        service.updateStudent(2, "Updated", 80);
        assertEquals(80, service.getStudentById(2).getMarks());
    }
}
