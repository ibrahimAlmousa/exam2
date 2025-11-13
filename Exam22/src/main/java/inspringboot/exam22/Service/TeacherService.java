package inspringboot.exam22.Service;


import inspringboot.exam22.Model.Student;
import inspringboot.exam22.Model.Teacher;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class TeacherService {

    ArrayList<Teacher> teachers = new ArrayList<>();


    public void addTeacher(Teacher teacher){
        teachers.add(teacher);
    }

    public boolean updateTeacher(String id , Teacher teacher){
        for (int i = 0; i < teachers.size(); i++) {
            if(teachers.get(i).getId().equals(id)){
                teachers.set(i,teacher);
                return true ;
            }

        }
        return false ;
    }

    public boolean deleteTeacher(String id){
        for (int i = 0; i < teachers.size(); i++) {
            if(teachers.get(i).getId().equals(id)){
                teachers.remove(i);
                return true ;
            }

        }
        return false ;
    }

    public Teacher getById(String id){
        for(Teacher t : teachers){
            if(t.getId().equals(id)){
                return t ;
            }
        }
        return null ;
    }

    public ArrayList<Teacher> getBySalary(int salary){
        ArrayList<Student> result = new ArrayList<>();
        for(Teacher t : teachers) {
            if(t.getSalary()>=salary){
                teachers.add(t);
            }
        }
        return teachers ;
    }

}
