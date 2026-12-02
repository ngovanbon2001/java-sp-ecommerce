package chinese_learning_app.request.user;

import chinese_learning_app.request.BaseRequest;
import chinese_learning_app.validator.ValidRole;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class RegisterRequest extends BaseRequest {
    @NotBlank(message = BaseRequest.NOT_BLANK)
    @Size(min = 2, max = 150, message = BaseRequest.SIZE)
    private String fullName;

    @NotBlank(message = BaseRequest.NOT_BLANK)
    @Email(message = BaseRequest.EMAIL_INVALID)
    @Size(max = 190, message = BaseRequest.MAX_LENGTH)
    private String email;

    @Pattern(regexp = "^(\\+84|0)[0-9]{9,10}$", message = BaseRequest.PHONE_INVALID)
    @Size(max = 20, message = BaseRequest.MAX_LENGTH)
    private String phone;

    @NotBlank(message = BaseRequest.NOT_BLANK)
    @Size(min = 8, max = 100, message = BaseRequest.SIZE)
    private String password;

    @NotBlank(message = BaseRequest.NOT_BLANK)
    @ValidRole
    private String role;
}
