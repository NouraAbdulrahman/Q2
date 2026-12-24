package com.example.demo.Controller;

import com.example.demo.Api.ApiResponse;
import com.example.demo.Model.Student;
import com.example.demo.Model.Teacher;
import com.example.demo.Service.SchoolServiceStudent;
import com.example.demo.Service.SchoolSrtviceTeatcher;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/school")
public class SchoolController {

    private final SchoolServiceStudent service;
    private final SchoolSrtviceTeatcher srtviceTeatcher;

    //-----------getAllStudent----------------------
    @GetMapping("/getStudent")
    public ResponseEntity<?>getStudent(){
        ArrayList<Student> students=service.getStudents();
        return ResponseEntity.status(200).body(students);
    }

    //-----------AddNewStudent----------------------

    @PostMapping("/addStudent")
       public ResponseEntity<?>addStudent(@RequestBody @Valid Student student, Errors errors){

        if (errors.hasErrors()){
            String massage=errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(massage);
        }
        service.add(student);
        return ResponseEntity.status(200).body(new ApiResponse("Student add successfully"));

}
//-----------UpdateStudent----------------------
    @PutMapping("/updateStudent/{id}")
    public ResponseEntity<?>updateStudent(@PathVariable String id,@RequestBody @Valid Student student,Errors errors) {
        if (errors.hasErrors()) {
            String massage = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(massage);

        }
        boolean isUpdate = service.updateStudent(id, student);

        if (isUpdate) {
            return ResponseEntity.status(200).body(new ApiResponse("Student Update successfully"));
        }
        return ResponseEntity.status(404).body(new ApiResponse("Student not found"));
    }
    //-----------------DeleteStudent--------------------------
    @DeleteMapping("/deleteStudent/{id}")
    public ResponseEntity<?>deleteStudent(@PathVariable String id) {
        boolean isDelete = service.deleteStudent(id);
        if (isDelete) {
            return ResponseEntity.status(200).body(new ApiResponse("Student delete successfully"));
        }
        return ResponseEntity.status(404).body(new ApiResponse("Student not found"));
    }
    //-----------------GetAllTeachers--------------------------
    @GetMapping("/getTeacher")
    public ResponseEntity<?>getAllTeachers(){
        ArrayList<Teacher>teachers=srtviceTeatcher.getTeachers();

        return ResponseEntity.status(200).body(teachers);
    }
    //-----------------AddNowTeachers--------------------------
    @PostMapping("/addTeacher")
     public ResponseEntity<?>AddNowTeachers(@RequestBody @Valid Teacher teacher,Errors errors){
        if (errors.hasErrors()){
            String massage = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(massage);
        }
        srtviceTeatcher.addTeachers(teacher);
        return ResponseEntity.status(200).body(new ApiResponse("Teacher add Successfully"));

       }

    //-----------------UpdateTeachers--------------------------
    @PutMapping("/updateTeacher/{id}")
    public ResponseEntity<?>UpdateTeachers(@PathVariable String id,@RequestBody @Valid Teacher teacher,Errors errors){
        if (errors.hasErrors()){
            String massage = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(massage);
        }
        boolean isUpdateTeacher=srtviceTeatcher.UpdateTeacher(id,teacher);
        if (isUpdateTeacher){
            return ResponseEntity.status(200).body(new ApiResponse("Teacher update successfully"));
        }
        return ResponseEntity.status(404).body(new ApiResponse("Teacher not found"));
    }

    //-----------------DeleteTeachers--------------------------

@DeleteMapping("/deleteTetcher/{id}")
    public ResponseEntity<?>DeleteTeachers(@PathVariable String id){
        boolean isDeleteTeachers=srtviceTeatcher.DeleteTeachers(id);
        if (isDeleteTeachers){
            return ResponseEntity.status(200).body(new ApiResponse("Teacher Delete Successfully"));
        }
        return ResponseEntity.status(404).body(new ApiResponse("Teacher not found"));

    }

    //---------------EndpointStudentName------------
    @GetMapping("/EndpointStudentName/{name}")
    public ResponseEntity<?>EndpointStudentName(@PathVariable String name){
        boolean EndpointStudentName=service.EndpointStudentName(name);
    }


}



