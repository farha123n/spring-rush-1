package UserDto;

import lombok.Data;

@Data
public class UserResponseDto {
    Long id;
    String fullName;
    String email;
    String bio;
}
