package com.vikrant.StudentService;

import java.util.ArrayList;

import com.vikrant.Entity.Student;
import com.vikrant.StudentDao.Dao;

public class Service {

    Dao d = new Dao();

    public String saveall(ArrayList<Student> s) {
        return d.saveall(s);
    }

    public String saveone(Student s) {
        return d.saveone(s);
    }

    public Student getbyid(int id) {
        return d.getbyid(id);
    }

    public String deletebyid(int id) {
        return d.deletebyid(id);
    }
}
