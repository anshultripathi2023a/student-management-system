package com.sms;

import com.sms.model.Student;
import com.sms.service.*;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        StudentService service = new StudentServiceImpl();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n1.Add 2.View 3.Update 4.Delete 5.Exit");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Name: ");
                    String name = sc.nextLine();
                    System.out.print("Marks: ");
                    double marks = sc.nextDouble();
                    service.addStudent(new Student(id, name, marks));
                    break;

                case 2:
                    service.getAllStudents().forEach(System.out::println);
                    break;

                case 3:
                    System.out.print("ID: ");
                    id = sc.nextInt();
                    sc.nextLine();
                    System.out.print("New Name: ");
                    name = sc.nextLine();
                    System.out.print("New Marks: ");
                    marks = sc.nextDouble();
                    service.updateStudent(id, name, marks);
                    break;

                case 4:
                    System.out.print("ID: ");
                    id = sc.nextInt();
                    service.deleteStudent(id);
                    break;

                case 5:
                    System.exit(0);
            }
        }
    }
}
