package com.supernovayash.rest.API;

import com.supernovayash.rest.Repository.StudentRepo;
import com.supernovayash.rest.Student;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;

import java.util.Arrays;
import java.util.List;

@Path("/students")
public class Studentapi {

    StudentRepo repo=new StudentRepo();

    @GET
    @Path("/all")
    @Produces(MediaType.APPLICATION_XML)
    public List<Student> getStudent(){
        return repo.getStudents();
    }


    @POST
    @Path("/add")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Student createStudent(Student s1){
        repo.create(s1);
        return s1;

    }

    @GET
    @Path("/{id}")
    @Produces(MediaType.APPLICATION_XML)
    public Student getStudentById(@PathParam("id") int id){
        return repo.getStudentById(id);
    }


}
