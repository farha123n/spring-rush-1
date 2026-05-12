package UserDto;

import jakarta.persistence.Column;
import lombok.Data;

import java.util.function.UnaryOperator;

@Data
public class UserRequestDto {
    private  String fullName;
    @Column(unique = true)
    private  String email;
    private  String bio;
}
