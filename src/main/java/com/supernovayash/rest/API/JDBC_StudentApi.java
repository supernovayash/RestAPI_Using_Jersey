package com.supernovayash.rest.API;


import com.supernovayash.rest.Repository.JDBC_StudentRepo;
import com.supernovayash.rest.Student;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;

import java.sql.SQLException;
import java.util.List;

@Path("/jdbcstudents")
public class JDBC_StudentApi {

    JDBC_StudentRepo repo =new JDBC_StudentRepo();


    // =======================
    // GET ALL STUDENTS
    // URL: /api/jdbcstudents/all
    // =======================
    @GET
    @Path("/all")
    @Produces(MediaType.APPLICATION_JSON)
    public List<Student> getAllStudents() throws SQLException {

        return repo.getAllStudent();

    }

    // =======================
    // GET STUDENT BY ID
    // URL: /api/jdbcstudents/101
    // =======================
    @GET
    @Path("/{id}")
    @Produces(MediaType.APPLICATION_JSON)
    public Student getStudentById(@PathParam("id") int id) throws SQLException {

        return repo.getStudentById(id);

    }

    // =======================
    // ADD NEW STUDENT
    // URL: /api/jdbcstudents/add
    // =======================
    @POST
    @Path("/add")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Student createStudent(Student student) throws SQLException {

        repo.create(student);

        return student;

    }

    // update student in db using api
    @PUT
    @Path("/update")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Student updateStudent(Student student) throws SQLException {

        repo.Update(student);

        return student;
    }

}

