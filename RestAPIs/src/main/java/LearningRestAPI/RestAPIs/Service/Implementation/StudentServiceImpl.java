package LearningRestAPI.RestAPIs.Service.Implementation;

import LearningRestAPI.RestAPIs.DTO.studentDTO;
import LearningRestAPI.RestAPIs.Entity.student;
import LearningRestAPI.RestAPIs.Repository.StudentRepository;
import LearningRestAPI.RestAPIs.Service.StudentService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository;
    //Use for more convenient than using .stream to convert student class to studentDTO.
    private final ModelMapper modelMapper;

    @Override
    public List<studentDTO> getAllStudent() {
        List<student> students = studentRepository.findAll();
        List<studentDTO> studentDTOS = students.stream()
                .map(student -> new studentDTO(student.getID(), student.getName(), student.getEmail()))
                .toList();
        return studentDTOS;
    }

    @Override
    public studentDTO getStudentByID(Long id) {
        student student = studentRepository.findById(id).orElseThrow(()-> new IllegalArgumentException("Student not found with id"+ id));
        return modelMapper.map(student,studentDTO.class);
    }
}
