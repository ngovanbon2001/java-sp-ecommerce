package chinese_learning_app.controller;

import chinese_learning_app.common.BaseResponse;
import chinese_learning_app.dto.auth.AuthTokenResponse;
import chinese_learning_app.dto.auth.ForgotPasswordRequest;
import chinese_learning_app.dto.auth.LoginRequest;
import chinese_learning_app.dto.auth.RefreshTokenRequest;
import chinese_learning_app.dto.auth.RegisterRequest;
import chinese_learning_app.dto.auth.ResetPasswordRequest;
import chinese_learning_app.exception.BizException;
import chinese_learning_app.service.AuthService;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/auth")
@Tag(name = "Auth", description = "Authentication API")
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    public BaseResponse<String> register(@Valid @RequestBody RegisterRequest request) throws BizException {
        authService.register(request);
        return BaseResponse.success("Registered");
    }

    @PostMapping("/login")
    public BaseResponse<AuthTokenResponse> login(@Valid @RequestBody LoginRequest request) throws BizException {
        return BaseResponse.success(authService.login(request));
    }

    @PostMapping("/forgot-password")
    public BaseResponse<String> forgotPassword(@Valid @RequestBody ForgotPasswordRequest request) throws BizException {
        authService.forgotPassword(request);
        return BaseResponse.success("OTP sent to email");
    }

    @PostMapping("/reset-password")
    public BaseResponse<String> resetPassword(@Valid @RequestBody ResetPasswordRequest request) throws BizException {
        authService.resetPassword(request);
        return BaseResponse.success("Password updated");
    }

    @PostMapping("/refresh-token")
    public BaseResponse<AuthTokenResponse> refreshToken(@Valid @RequestBody RefreshTokenRequest request) throws BizException {
        return BaseResponse.success(authService.refreshToken(request));
    }
}
