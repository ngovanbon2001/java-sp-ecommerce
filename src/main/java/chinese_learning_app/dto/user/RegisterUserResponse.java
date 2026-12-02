package chinese_learning_app.dto.user;

import chinese_learning_app.entity.User;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.LocalDateTime;

@Getter
@AllArgsConstructor
public class RegisterUserResponse {

    private Long id;

    private String fullName;

    private String email;

    private String phone;

    private User.Role role;

    private User.Status status;

    private String avatarUrl;

    private LocalDateTime createdAt;
}
