package LearningRestAPI.RestAPIs.Service;

import LearningRestAPI.RestAPIs.DTO.studentDTO;

import java.util.List;

public interface StudentService {
    List<studentDTO> getAllStudent();

    studentDTO getStudentByID(Long id);
}
