package LearningRestAPI.RestAPIs.DTO;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class AddStudentDto {
    @NotBlank(message = "Must fill the name")
    @Size(min = 3, max = 50 , message = "Name must be of size 3 to 50 letters")
    private String name;

    @Email
    @NotBlank(message = "Email can't be blank")
    private String email;
}
