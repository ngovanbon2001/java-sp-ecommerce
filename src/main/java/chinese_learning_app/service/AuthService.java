package chinese_learning_app.service;

import chinese_learning_app.dto.auth.AuthTokenResponse;
import chinese_learning_app.dto.auth.ForgotPasswordRequest;
import chinese_learning_app.dto.auth.LoginRequest;
import chinese_learning_app.dto.auth.RefreshTokenRequest;
import chinese_learning_app.dto.auth.RegisterRequest;
import chinese_learning_app.dto.auth.ResetPasswordRequest;
import chinese_learning_app.entity.Customer;
import chinese_learning_app.entity.CustomerProvider;
import chinese_learning_app.entity.CustomerRole;
import chinese_learning_app.exception.BizException;
import chinese_learning_app.repository.CustomerRepository;
import chinese_learning_app.security.CustomerPrincipal;
import chinese_learning_app.security.JwtTokenProvider;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Locale;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final CustomerRepository customerRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtTokenProvider jwtTokenProvider;
    private final OtpService otpService;

    @Transactional
    public void register(RegisterRequest request) throws BizException {
        String email = normalizeEmail(request.getEmail());
        if (customerRepository.existsByEmail(email)) {
            throw new BizException("Email already exists");
        }

        Customer customer = new Customer();
        customer.setEmail(email);
        customer.setPassword(passwordEncoder.encode(request.getPassword()));
        customer.setRole(CustomerRole.ROLE_USER);
        customer.setProvider(CustomerProvider.LOCAL);

        customerRepository.save(customer);
    }

    public AuthTokenResponse login(LoginRequest request) throws BizException {
        String email = normalizeEmail(request.getEmail());
        Customer customer = customerRepository.findByEmail(email)
                .orElseThrow(() -> new BizException("Invalid email or password"));

//        if (customer.getProvider() != CustomerProvider.LOCAL) {
//            throw new BizException("This account uses social login");
//        }

        if (customer.getPassword() == null || !passwordEncoder.matches(request.getPassword(), customer.getPassword())) {
            throw new BizException("Invalid email or password");
        }

        return issueTokens(customer);
    }

    public void forgotPassword(ForgotPasswordRequest request) throws BizException {
        String email = normalizeEmail(request.getEmail());
        Customer customer = customerRepository.findByEmail(email)
                .orElseThrow(() -> new BizException("Email not found"));
        if (customer.getProvider() != CustomerProvider.LOCAL) {
            throw new BizException("This account uses social login");
        }
        otpService.sendForgotPasswordOtp(email);
    }

    @Transactional
    public void resetPassword(ResetPasswordRequest request) throws BizException {
        String email = normalizeEmail(request.getEmail());
        Customer customer = customerRepository.findByEmail(email)
                .orElseThrow(() -> new BizException("Email not found"));

        if (customer.getProvider() != CustomerProvider.LOCAL) {
            throw new BizException("This account uses social login");
        }

        otpService.verifyOtpAndConsume(email, request.getOtp());

        customer.setPassword(passwordEncoder.encode(request.getNewPassword()));
        customerRepository.save(customer);
    }

    public AuthTokenResponse refreshToken(RefreshTokenRequest request) throws BizException {
        String refreshToken = request.getRefreshToken();
        if (!jwtTokenProvider.validateRefreshToken(refreshToken)) {
            throw new BizException("Refresh token is invalid or expired");
        }

        String email = jwtTokenProvider.getSubject(refreshToken);
        if (email == null) {
            throw new BizException("Refresh token is invalid");
        }

        Customer customer = customerRepository.findByEmail(normalizeEmail(email))
                .orElseThrow(() -> new BizException("User not found"));
        return issueTokens(customer);
    }

    @Transactional
    public AuthTokenResponse loginWithGoogle(String email) throws BizException {
        String normalizedEmail = normalizeEmail(email);
        if (normalizedEmail == null || normalizedEmail.isBlank()) {
            throw new BizException("Google account does not contain email");
        }

        Customer customer = customerRepository.findByEmail(normalizedEmail)
                .orElseGet(() -> {
                    Customer created = new Customer();
                    created.setEmail(normalizedEmail);
                    created.setRole(CustomerRole.ROLE_USER);
                    created.setProvider(CustomerProvider.GOOGLE);
                    return customerRepository.save(created);
                });

        if (customer.getProvider() == CustomerProvider.LOCAL) {
            throw new BizException("Email already registered with local account");
        }

        return issueTokens(customer);
    }

    public UserDetails loadUserByEmail(String email) {
        return customerRepository.findByEmail(normalizeEmail(email))
                .map(CustomerPrincipal::new)
                .orElse(null);
    }

    private AuthTokenResponse issueTokens(Customer customer) {
        String accessToken = jwtTokenProvider.generateAccessToken(customer);
        String refreshToken = jwtTokenProvider.generateRefreshToken(customer);
        return new AuthTokenResponse(
                accessToken,
                refreshToken,
                "Bearer",
                jwtTokenProvider.getAccessTokenExpirationSeconds()
        );
    }

    private String normalizeEmail(String email) {
        if (email == null) {
            return null;
        }
        return email.trim().toLowerCase(Locale.ROOT);
    }
}
