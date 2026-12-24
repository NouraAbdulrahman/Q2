package com.example.demo.Service;

import com.example.demo.Model.Teacher;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
  public class SchoolSrtviceTeatcher {
    ArrayList<Teacher>teachers=new ArrayList<>();

//-----------------serviceGetAllTeachers--------------------------

    public ArrayList<Teacher>getTeachers(){
        return teachers;
    }

    //-----------------AddNowTeachers--------------------------
  public void addTeachers(Teacher teacher){
        teachers.add(teacher);
}
    //-----------------UpdateTeachers--------------------------

    public boolean UpdateTeacher(String id ,Teacher teacher){
        for (int i=0;i<teachers.size();i++){
            if (teachers.get(i).getId().equals(id)){
                teachers.set(i,teacher);
                return true;
            }
        }
        return false;
    }

    //-----------------DeleteTeachers--------------------------
public boolean  DeleteTeachers(String id){
        for (int i=0;i<teachers.size();i++){
            if (teachers.get(i).getId().equals(id)){
                teachers.remove(i);
                return true;
            }
        }
        return false;
}

    //-----------------endpointTakeId --------------------------

    public boolean endpointTakeId(String id){
        ArrayList<Teacher>teachers1=new ArrayList<>();
        for (Teacher teacher:teachers){
            if (teacher.getId().equals(id)){
                teacher.setId(id);
                teachers1.add(teacher);

            }
        }
        return teachers1;

    }

    public ArrayList<Teacher> getTeachersBySalary(double salary) {

        ArrayList<Teacher> result = new ArrayList<>();

        for (Teacher t : teachers) {

            if (t.getSalary() > salary) {
                result.add(t);
            }
        }

        return result;
    }
}

}
