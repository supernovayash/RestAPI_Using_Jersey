package com.supernovayash.rest.Repository;

import com.supernovayash.rest.Student;

import java.util.ArrayList;
import java.util.List;

public class StudentRepo {


    List<Student> l1 =new ArrayList<>();


    public StudentRepo() {

        l1=new ArrayList<>();

        Student s1=new Student();
        s1.setName("Raghav");
        s1.setScore(98);
        s1.setId(101);

        Student s2=new Student();
        s2.setName("Ram");
        s2.setScore(90);
        s2.setId(102);

        l1.add(s1);
        l1.add(s2);



    }
    public List<Student> getStudents(){
        return l1;
    }
    public Student getStudentById(int id){
        for (Student a :l1){
            if(a.getId()==id){
                return a;
            }

        }

        return null;
    }

    public void create(Student s1) {
        l1.add(s1);


    }
}
