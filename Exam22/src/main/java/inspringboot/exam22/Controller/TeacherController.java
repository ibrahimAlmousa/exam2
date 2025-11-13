package inspringboot.exam22.Controller;


import inspringboot.exam22.ApiResponse.ApiResponse;
import inspringboot.exam22.Model.Teacher;
import inspringboot.exam22.Service.TeacherService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/Teacher")
@RequiredArgsConstructor
public class TeacherController {

    private final TeacherService teacherService;

    @PostMapping("/add-Teacher")
    public ResponseEntity<?> addTeacher(@RequestBody @Valid Teacher teacher , Errors errors){
        if(errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        teacherService.addTeacher(teacher);
        return ResponseEntity.status(200).body(new ApiResponse("added successfully"));
    }

    @PutMapping("/update-teacher/{id}")
    public ResponseEntity<?> updateTeacher(@PathVariable String id ,@RequestBody @Valid Teacher teacher , Errors errors){
        if(errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        teacherService.updateTeacher(id,teacher);
        return ResponseEntity.status(200).body(new ApiResponse("update"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteTeacher(@PathVariable String id){
        teacherService.deleteTeacher(id);
        return ResponseEntity.status(200).body(new ApiResponse("delete"));

    }

    @GetMapping("/get-by-id/{id}")
    public ResponseEntity<?> getById(@PathVariable String id){
        return ResponseEntity.status(200).body(teacherService.getById(id));
    }

    @GetMapping("/get-by-salary/{salary}")
    public ResponseEntity<?> getByMajor(@PathVariable int salary){
        return ResponseEntity.status(200).body(teacherService.getBySalary(salary));
    }
}
