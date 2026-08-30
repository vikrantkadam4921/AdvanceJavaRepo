package vikrant.xmlbased;

import java.util.List;

// import org.springframework.stereotype.Component;

public class college {

    String name;

    List<Student> student;

    // List<Address> address;

    public college(String name, List<Student> student) {
        this.name = name;
        this.student = student;
        // this.address = address;
    }

    public void show() {

        System.out.println("CollegeName = " + name);
        // student.display();
        for (Student student2 : student) {
            student2.display();
        }
    }

}
