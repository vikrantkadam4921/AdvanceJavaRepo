package com.vikrant.StudentController;

import java.util.ArrayList;

import com.vikrant.Entity.Student;
import com.vikrant.StudentService.Service;

public class Controller {

    Service ss = new Service();

    public String saveall(ArrayList<Student> s) {
        return ss.saveall(s);
    }

    public String saveone(Student s) {
        return ss.saveone(s);
    }

    public Student getbyid(int id) {
        return ss.getbyid(id);
    }

    public String deletebyid(int id) {
       return ss.deletebyid(id);
    }
}
