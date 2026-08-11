/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package studentmanagementsystem;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class StudentDAO {

    public boolean addStudent(Student student) {

    String sql = "INSERT INTO students(id, name, age, department) VALUES (?, ?, ?, ?)";

    try {

        Connection con = DBConnection.getConnection();

        PreparedStatement pst = con.prepareStatement(sql);

        pst.setInt(1, student.getId());
        pst.setString(2, student.getName());
        pst.setInt(3, student.getAge());
        pst.setString(4, student.getDepartment());

        pst.executeUpdate();

        pst.close();
        con.close();

        return true;

    } catch (Exception e) {

        e.printStackTrace();

        return false;
    }
}
        public void displayStudents() {

    String sql = "SELECT * FROM students";

    try {

        Connection con = DBConnection.getConnection();

        Statement st = con.createStatement();

        ResultSet rs = st.executeQuery(sql);

        System.out.println("\n----- Student Records -----");

        while (rs.next()) {

            System.out.println("ID: " + rs.getInt("id"));
            System.out.println("Name: " + rs.getString("name"));
            System.out.println("Age: " + rs.getInt("age"));
            System.out.println("Department: " + rs.getString("department"));
            System.out.println("----------------------------");
        }

        rs.close();
        st.close();
        con.close();

    } catch (Exception e) {
        e.printStackTrace();
    }
}
        public void updateStudent(Student student) {

    String sql = "UPDATE students SET name=?, age=?, department=? WHERE id=?";

    try {

        Connection con = DBConnection.getConnection();

        PreparedStatement pst = con.prepareStatement(sql);

        pst.setString(1, student.getName());
        pst.setInt(2, student.getAge());
        pst.setString(3, student.getDepartment());
        pst.setInt(4, student.getId());

        int rows = pst.executeUpdate();

        if(rows > 0){
            System.out.println("Student Updated Successfully!");
        }else{
            System.out.println("Student ID Not Found!");
        }

        pst.close();
        con.close();

    } catch (Exception e) {
        e.printStackTrace();
    }
}
        public void deleteStudent(int id) {

    String sql = "DELETE FROM students WHERE id=?";

    try {

        Connection con = DBConnection.getConnection();

        PreparedStatement pst = con.prepareStatement(sql);

        pst.setInt(1, id);

        int rows = pst.executeUpdate();

        if(rows > 0){
            System.out.println("Student Deleted Successfully!");
        }else{
            System.out.println("Student ID Not Found!");
        }

        pst.close();
        con.close();

    } catch (Exception e) {
        e.printStackTrace();
    }
}
        public List<Student> getAllStudents() {

    List<Student> students = new ArrayList<>();

    String sql = "SELECT * FROM students";

    try {

        Connection con = DBConnection.getConnection();

        PreparedStatement pst = con.prepareStatement(sql);

        ResultSet rs = pst.executeQuery();

        while (rs.next()) {

            int id = rs.getInt("id");

            String name = rs.getString("name");

            int age = rs.getInt("age");

            String department = rs.getString("department");

            Student student = new Student(
                    id,
                    name,
                    age,
                    department
            );

            students.add(student);
        }

        rs.close();
        pst.close();
        con.close();

    } catch (Exception e) {

        e.printStackTrace();
    }

    return students;
}
        public Student searchStudent(int id) {

    String sql = "SELECT * FROM students WHERE id=?";

    try {

        Connection con = DBConnection.getConnection();

        PreparedStatement pst = con.prepareStatement(sql);

        pst.setInt(1, id);

        ResultSet rs = pst.executeQuery();

        if (rs.next()) {

            Student student = new Student(
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getInt("age"),
                    rs.getString("department")
            );

            rs.close();
            pst.close();
            con.close();

            return student;
        }

        rs.close();
        pst.close();
        con.close();

    } catch (Exception e) {

        e.printStackTrace();
    }

    return null;
}
        

}

