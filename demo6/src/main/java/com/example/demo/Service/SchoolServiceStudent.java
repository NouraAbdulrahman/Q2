package com.example.demo.Service;


import com.example.demo.Model.Student;
import com.example.demo.Model.Teacher;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class SchoolServiceStudent {

    ArrayList<Student>students=new ArrayList<>();


//-----------------serviceGetAllStudent--------------------------
    public ArrayList<Student>getStudents(){
        return students;
    }

    //-----------------serviceAddNewStudent--------------------------
    public void add(Student student){
        students.add(student);
    }
    //-----------------serviceUpdateStudent--------------------------

    public boolean updateStudent(String id,Student student){

        for (int i=0;i<students.size();i++){
            if (students.get(i).getId().equals(id)){
                students.set(i,student);

                return true;
            }
        }
        return false;
    }
    // Get student by ID
    public Student getStudentByID(String ID) {

        for (Student s : students) {

            if (s.getID().equals(ID)) {
                return s;
            }
        }

        return null;
    }

    // Get students by major
    public ArrayList<Student> getStudentsByMajor(String major) {

        ArrayList<Student> result = new ArrayList<>();

        for (Student s : students) {

            if (s.getMajor().equalsIgnoreCase(major)) {
                result.add(s);
            }
        }

        return result;
    }
}



    public ArrayList<Teacher> getTeachersBySalary(double salary) {

        ArrayList<Teacher> result = new ArrayList<>();

        for (Teacher t : Teacher) {

            if (t.getSalary() > salary) {
                result.add(t);
            }
        }

        return result;
    }
}

