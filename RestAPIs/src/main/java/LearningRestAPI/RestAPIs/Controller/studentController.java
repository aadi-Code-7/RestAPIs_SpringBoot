package LearningRestAPI.RestAPIs.Controller;

import LearningRestAPI.RestAPIs.DTO.studentDTO;
import LearningRestAPI.RestAPIs.Service.StudentService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class studentController {

    /*
This will have direct control of the persistence layer rather than the service layer.
    private final StudentRepository studentRepository;
so we connect with the service layer instead.
*/

    private final StudentService studentService;

    @GetMapping("/students")
    public List<studentDTO> getAllStudents(){
        return studentService.getAllStudent();
    }
    @GetMapping("/students/{ID}")
    public studentDTO getAllStudentsByID(@PathVariable Long ID){
        return studentService.getStudentByID(ID);
    }
}
