package LearningRestAPI.RestAPIs.Controller;

import LearningRestAPI.RestAPIs.DTO.AddStudentDto;
import LearningRestAPI.RestAPIs.DTO.studentDTO;
import LearningRestAPI.RestAPIs.Service.StudentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequiredArgsConstructor
@RequestMapping("/students")
public class studentController {

    /*
This will have direct control of the persistence layer rather than the service layer.
    private final StudentRepository studentRepository;
so we connect with the service layer instead.
*/

    private final StudentService studentService;

//    @GetMapping("/students") //No need for uri after use of RequestMapping.
    @GetMapping
    public ResponseEntity<List<studentDTO>> getAllStudents(){
//        return ResponseEntity.status(HttpStatus.OK).body(studentService.getAllStudent());
        return ResponseEntity.ok(studentService.getAllStudent()); //responseEntity shows both status code and body.
    }
//    @GetMapping("/students/{ID}") //RequestMapping used
    @GetMapping("/{ID}")
    public ResponseEntity<studentDTO> getAllStudentsByID(@PathVariable Long ID){
//        return studentService.getStudentByID(ID);
        return ResponseEntity.ok(studentService.getStudentByID(ID));
    }

    @PostMapping
    public ResponseEntity<studentDTO> createNew(@RequestBody @Valid AddStudentDto addStudentDto){
        return ResponseEntity.status(HttpStatus.CREATED).body(studentService.createNew(addStudentDto));
    }

    @DeleteMapping("/{ID}")
    public ResponseEntity<Void> deleteStudent(@PathVariable Long ID ){
        studentService.deleteStudentById(ID);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{ID}")
    public ResponseEntity<studentDTO> updateStudent(@PathVariable Long ID,
                                                    @RequestBody AddStudentDto addStudentDto){
        return ResponseEntity.ok(studentService.updateStudent(ID,addStudentDto));
    }

    @PatchMapping("/{ID}")
    public ResponseEntity<studentDTO> updatePartiallyStudent(@PathVariable Long ID,
                                                             @RequestBody Map<String, Object> update){
        return ResponseEntity.ok(studentService.updatePartiallyStudent(ID, update));
    }
}
