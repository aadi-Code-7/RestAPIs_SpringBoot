package LearningRestAPI.RestAPIs.Service;

import LearningRestAPI.RestAPIs.DTO.AddStudentDto;
import LearningRestAPI.RestAPIs.DTO.studentDTO;

import java.util.List;
import java.util.Map;
import java.util.Objects;

public interface StudentService {
    List<studentDTO> getAllStudent();

    studentDTO getStudentByID(Long id);

    studentDTO createNew(AddStudentDto addStudentDto);

    void deleteStudentById(Long id);

    studentDTO updateStudent(Long id, AddStudentDto addStudentDto);

    studentDTO updatePartiallyStudent(Long id, Map<String, Object> update);
}
