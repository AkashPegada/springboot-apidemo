package com.helloworld.apidemo.controller;

import com.helloworld.apidemo.bean.Student;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
public class StudentController {

    //http://localhost:8080/student
    @GetMapping("/student")
    public Student getStudent(){
        Student student=new Student(
                17,
                "Akash",
                "Pegada"
        );
        return student;
    }

//    //http://localhost:8080/students
    @GetMapping("/students")
    public List<Student> getStudents(){
        List<Student> students=new ArrayList<>();
        students.add(new Student(2, "Akash", "Pegada"));
        students.add(new Student(17, "Sonny", "Hayes"));
        students.add(new Student(7, "Dhoni", "Mahendra"));
        return students;
    }
//
//    // http://localhost:8080/student/17
//    //{id} =17 is the URI template variable is assigned through @PathVariable
    @GetMapping("/student/{id}")
    public Student getStudentByPathVariable(@PathVariable int id){ //
        return (new Student(id, "Akash", "Pegada"));
    }
//
//    // http://localhost:8080/student/17/Akash/Pegada
//   //@PathVariables needs to be mentioned with URI template variable name if we use diff names for method parameters of the REST API method
    @GetMapping("/student/{id}/{first-name}/{last-name}") // the naming convention of template URI variables if there are two words in single variable
    public Student getStudentByPathVariable(@PathVariable("id") int studentID,
                                            @PathVariable("first-name") String Firstname,
                                            @PathVariable("last-name") String Lastname){
        return new Student(studentID, Firstname, Lastname);
    }

    // http://localhost:8080/student/query?id=7&FirstName=Akash&LastName=Sunny
    //@RequestParam is used to retrieve the query values and assign them to the method parameters
    @GetMapping("/student/query")
    public Student getStudentByRequestParam(@RequestParam int id,
                                            @RequestParam String FirstName,
                                            @RequestParam String LastName){
        return new Student(id, FirstName, LastName );
    }
}
