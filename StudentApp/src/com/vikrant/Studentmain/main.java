package com.vikrant.Studentmain;

import java.util.ArrayList;

import com.vikrant.Entity.Student;
import com.vikrant.StudentController.Controller;

public class main {

    public static void main(String[] args) {

        Controller c = new Controller();

        // ArrayList<Student> student = new ArrayList<>(); 

        // student.add(new Student(1, "Vikrant", "Mumbai", 20));
        // student.add(new Student(2, "Rahul", "Pune", 21));
        // student.add(new Student(3, "Amit", "Nashik", 19));
        // student.add(new Student(4, "Rohit", "Sangli", 22));
        // student.add(new Student(5, "Akash", "Kolhapur", 20));
        // student.add(new Student(6, "Sanket", "Satara", 21));
        // student.add(new Student(7, "Pratik", "Solapur", 23));
        // student.add(new Student(8, "Omkar", "Nagpur", 19));
        // student.add(new Student(9, "Saurabh", "Thane", 22));
        // student.add(new Student(10, "Kunal", "Navi Mumbai", 20));
        // student.add(new Student(11, "Aditya", "Aurangabad", 21));
        // student.add(new Student(12, "Tejas", "Latur", 20));
        // student.add(new Student(13, "Nikhil", "Karad", 22));
        // student.add(new Student(14, "Yash", "Jalgaon", 19));
        // student.add(new Student(15, "Pranav", "Ahmednagar", 21));

        // String msg = c.saveall(student);
        // System.out.println(msg);

        // String msg = c.saveone(new Student(16, "Kru$hna", "Mumbai", 22));

        // System.out.println(msg);

        // Student student = c.getbyid(16);

        // System.out.println(student.getId());
        // System.out.println(student.getName());
        // System.out.println(student.getCity());
        // System.out.println(student.getAge());


        String msg= c.deletebyid(15);
        System.out.println(msg);
    }
}
