package LearningRestAPI.RestAPIs.Service.Implementation;

import LearningRestAPI.RestAPIs.DTO.AddStudentDto;
import LearningRestAPI.RestAPIs.DTO.studentDTO;
import LearningRestAPI.RestAPIs.Entity.student;
import LearningRestAPI.RestAPIs.Repository.StudentRepository;
import LearningRestAPI.RestAPIs.Service.StudentService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;
import java.util.Map;
import java.util.Objects;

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

    @Override
    public studentDTO createNew(AddStudentDto addStudentDto) {
        student newStudent = modelMapper.map(addStudentDto,student.class);
        student student = studentRepository.save(newStudent);
        return modelMapper.map(student,studentDTO.class);
    }

    @Override
    public void deleteStudentById(Long id) {
        if (!studentRepository.existsById(id)){
            throw new  IllegalArgumentException("Student no found with id " + id);
        }
        studentRepository.deleteById(id);
    }

    @Override
    public studentDTO updateStudent(Long id, AddStudentDto addStudentDto) {
        student student = studentRepository.findById(id)
                .orElseThrow(()-> new IllegalArgumentException("Student not found with id " + id));
        modelMapper.map(addStudentDto,student);
        student = studentRepository.save(student);
        return modelMapper.map(student,studentDTO.class);
    }

    @Override
    public studentDTO updatePartiallyStudent(Long id, Map<String, Object> update) {
        student student = studentRepository.findById(id)
                .orElseThrow(()-> new IllegalArgumentException("Student not found with id " + id ));

        update.forEach((field,value)->{
            switch (field){
                case "name" :
                    student.setName((String) value);
                    break;
                case "email" :
                    student.setEmail((String) value);
                    break;
                default:
                    throw new IllegalArgumentException("Field is not supported");

            }
        });
        student newStudent = studentRepository.save(student);
        return modelMapper.map(newStudent,studentDTO.class);
    }
}
