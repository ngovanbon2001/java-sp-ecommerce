package chinese_learning_app.dto.auth;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class AuthTokenResponse {

    private String accessToken;

    private String refreshToken;

    private String tokenType;

    private long accessTokenExpiresIn;
}
