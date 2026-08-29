package com.vikrant.StudentDao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import com.vikrant.Entity.Student;
import com.vikrant.JdbcConnection.jdbcConn;

public class Dao {

    Connection con = jdbcConn.getConnection();
    PreparedStatement pst = null;

    public String saveall(ArrayList<Student> s) {

        try {
            pst = con.prepareStatement("insert into student values(?,?,?,?)");

            for (Student student : s) {

                pst.setInt(1, student.getId());
                pst.setString(2, student.getName());
                pst.setString(3, student.getCity());
                pst.setInt(4, student.getAge());

                pst.execute();
            }
        } catch (SQLException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        } finally {
            try {
                con.close();
                pst.close();
            } catch (SQLException e) {
                // TODO Auto-generated catch block
                e.printStackTrace();
            }
        }

        return "Data all saved Successfully.....";
    }

    // ============================================================

    public String saveone(Student student) {

        try {
            pst = con.prepareStatement("insert into student values(?,?,?,?)");

            pst.setInt(1, student.getId());
            pst.setString(2, student.getName());
            pst.setString(3, student.getCity());
            pst.setInt(4, student.getAge());

            pst.execute();

        } catch (SQLException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        } finally {
            try {
                con.close();
                pst.close();
            } catch (SQLException e) {
                // TODO Auto-generated catch block
                e.printStackTrace();
            }
        }

        return "Data One Saved Successfully....";
    }

    // =========================================================

    public Student getbyid(int id) {

        Student s = null;

        try {
            pst = con.prepareStatement("select * from student where id = ?");

            pst.setInt(1, id);

            ResultSet rs = pst.executeQuery();

            if (rs.next()) {
                int Id = rs.getInt("id");
                String name = rs.getString("name");
                String city = rs.getString("city");
                int age = rs.getInt("age");

                s = new Student(Id, name, city, age);

            }

        } catch (SQLException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        } finally {
            try {
                con.close();
                pst.close();
            } catch (SQLException e) {
                // TODO Auto-generated catch block
                e.printStackTrace();
            }
        }

        return s;
    }

    // ============================================================

    public String deletebyid(int id) {

        try {
            pst = con.prepareStatement("delete from student where id =?");

            pst.setInt(1, id);

            pst.execute();
        } catch (SQLException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        } finally {
            try {
                con.close();
                pst.close();
            } catch (SQLException e) {
                // TODO Auto-generated catch block
                e.printStackTrace();
            }
        }

        return "Data Deleted Succ of ID = "+id;
    }
}
