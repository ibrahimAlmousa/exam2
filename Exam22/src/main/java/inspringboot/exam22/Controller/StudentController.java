package inspringboot.exam22.Controller;

import inspringboot.exam22.ApiResponse.ApiResponse;
import inspringboot.exam22.Model.Student;
import inspringboot.exam22.Service.StudentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.concurrent.locks.ReentrantLock;

@RestController
@RequestMapping("/api/v1/student1")
@RequiredArgsConstructor
public class StudentController {

    private final StudentService studentService;

    @GetMapping("/get-students")
    public ResponseEntity<?> getStudents(){
        return ResponseEntity.status(200).body(studentService.getStudents());
    }


    @PostMapping("/add-student")
    public ResponseEntity<?> addStudent(@RequestBody @Valid Student student , Errors errors){
       if(errors.hasErrors()){
           String message = errors.getFieldError().getDefaultMessage();
           return ResponseEntity.status(400).body(message);
       }
       studentService.addStudent(student);
       return ResponseEntity.status(200).body(new ApiResponse("added successfully"));
    }

    @PutMapping ("/update-student/{id}")
    public ResponseEntity<?> updateStudent(@PathVariable String id ,@RequestBody @Valid Student student , Errors errors){
        if(errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        studentService.updateStudent(id,student);
        return ResponseEntity.status(200).body(new ApiResponse("update"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteStudent(@PathVariable String id){
        studentService.deleteStudent(id);
        return ResponseEntity.status(200).body(new ApiResponse("delete"));

    }

    @GetMapping("/get-by-id/{id}")
    public ResponseEntity<?> getById(@PathVariable String id){
        return ResponseEntity.status(200).body(studentService.getById(id));
    }

    @GetMapping("/get-by-major/{major}")
    public ResponseEntity<?> getByMajor(@PathVariable String major){
        return ResponseEntity.status(200).body(studentService.getByMajor(major));
    }
}
