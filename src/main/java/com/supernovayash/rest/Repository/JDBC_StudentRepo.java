package com.supernovayash.rest.Repository;
import com.supernovayash.rest.Student;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class JDBC_StudentRepo {

    Connection con = null ;

    public JDBC_StudentRepo() {

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            String url = "jdbc:mysql://localhost:3306/restapi";
            String username = "root";
            String password = "1234";

            con = DriverManager.getConnection(url, username, password);

            System.out.println("Connection Successful");
        }
        catch (Exception e) {
            e.printStackTrace();
        }
    }
// Fetch all Students
    public List<Student>  getAllStudent() throws SQLException {
        List<Student> ls=new ArrayList<>();
        String sql="select * from student";
        Statement st=con.createStatement();
        ResultSet rs=st.executeQuery(sql);

        while(rs.next()){

            Student s1=new Student();
            s1.setId(rs.getInt("id"));
            s1.setName(rs.getString("name"));
            s1.setScore(rs.getInt("score"));

            ls.add(s1);
        }
        return ls;
    }

// Get Student By Id
    public Student getStudentById(int id) throws SQLException {

        String sql = "SELECT * FROM student WHERE id = ?";

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, id);

        ResultSet rs = ps.executeQuery();

        Student s = new Student();

        if (rs.next()) {

            s.setId(rs.getInt("id"));
            s.setName(rs.getString("name"));
            s.setScore(rs.getInt("score"));

        }

        rs.close();
        ps.close();

        return s;
    }


    // create a object inside db using jdbc

    public void create(Student s) throws SQLException {

        String sql = "INSERT INTO student(id,name,score) VALUES(?,?,?)";

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, s.getId());
        ps.setString(2, s.getName());
        ps.setInt(3, s.getScore());

        ps.executeUpdate();

        ps.close();

    }
    // update Student Data in DataBase

    public void Update(Student s) throws SQLException {
        String checkSql="select * from student where id=?";
        PreparedStatement check = con.prepareStatement(checkSql);
        check.setInt(1, s.getId());

        ResultSet rs = check.executeQuery();

        if (rs.next()) {

            String updateSql = "UPDATE student SET name=?, score=? WHERE id=?";
            PreparedStatement ps = con.prepareStatement(updateSql);

            ps.setString(1, s.getName());
            ps.setInt(2, s.getScore());
            ps.setInt(3, s.getId());

            ps.executeUpdate();
            ps.close();

        } else {

            create(s);     // insert if id does not exist

        }

        rs.close();
        check.close();


    }

}
