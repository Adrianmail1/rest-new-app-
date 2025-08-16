package Pixel.academy.rest_new_app.rest;

import Pixel.academy.rest_new_app.entity.Student;
import jakarta.annotation.PostConstruct;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api")

public class StudentRestController {

    List<Student> theStudents =  new ArrayList <>();

    @PostConstruct
    public void loadData() {

       theStudents.add(new Student("Munteanu", "Eugen"));
       theStudents.add(new Student("Ojog", "Maria"));
       theStudents.add(new Student("Gonzalez", "Pedro"));
        }
    @GetMapping("/students" )
    public List<Student> getStudents()  {
    return theStudents;
    }
    @GetMapping("/students/{studentId}")
    public Student getStudent(@PathVariable int studentId){


        if((studentId>= theStudents.size()) || (studentId< 0)) {
        throw new StudentNotFoundExeption("Student id not found - " + studentId);
                }

        return theStudents.get(studentId);

    }

    @ExceptionHandler
    public ResponseEntity<StudentErrorResponse> handleException(StudentNotFoundExeption ex){
        StudentErrorResponse error = new StudentErrorResponse();

        error.setStatus(HttpStatus.NOT_FOUND.value());
        error.setMessage(ex.getMessage());
        error.setTimeStamp(System.currentTimeMillis());

        return new ResponseEntity<>(error,HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler
    public ResponseEntity<StudentErrorResponse> handleException(Exception ex) {
        StudentErrorResponse error = new StudentErrorResponse();

        error.setStatus(HttpStatus.BAD_REQUEST.value());
        error.setMessage("Eroare  ceva nu a mers bine.");
        error.setTimeStamp(System.currentTimeMillis());

        return new ResponseEntity<>(error, HttpStatus.BAD_REQUEST);
    }
}
