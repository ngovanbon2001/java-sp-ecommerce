package chinese_learning_app.service;

import chinese_learning_app.bo.AdminUserDetails;
import chinese_learning_app.entity.Customer;
import chinese_learning_app.entity.CustomerProvider;
import chinese_learning_app.entity.CustomerRole;
import chinese_learning_app.entity.User;
import chinese_learning_app.dto.user.RegisterUserResponse;
import chinese_learning_app.exception.BizException;
import chinese_learning_app.repository.UserRepository;
import chinese_learning_app.request.user.RegisterRequest;
import chinese_learning_app.util.JwtTokenUtil;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Locale;

@Service
public class UserService {

    private final UserRepository userRepository;


    private final PasswordEncoder passwordEncoder;

    private final JwtTokenUtil jwtTokenUtil;

    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder, JwtTokenUtil jwtTokenUtil) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtTokenUtil = jwtTokenUtil;
    }

    public String login(String email, String password) throws BizException {
        UserDetails userDetails = findByEmail(email);
        if (userDetails == null) throw new BizException("Tài khoản không tồn tại");
        if (!passwordEncoder.matches(password, userDetails.getPassword())) {
            throw new BizException("Mật khẩu không đúng");
        }
        UsernamePasswordAuthenticationToken authentication = new UsernamePasswordAuthenticationToken(userDetails, null, userDetails.getAuthorities());
        SecurityContextHolder.getContext().setAuthentication(authentication);
        return jwtTokenUtil.generateToken(userDetails);
    }


    public String refreshToken(String token) throws BizException {
        return jwtTokenUtil.refreshHeadToken(token);
    }

    public AdminUserDetails findByEmail(String username) {
        User user = userRepository.findByEmail(username);
        if (user == null) return null;
        return new AdminUserDetails(user);
    }

    public User save(User user) throws BizException {
        return userRepository.save(user);
    }

    public RegisterUserResponse register(RegisterRequest request) throws BizException {
        String email = normalizeEmail(request.getEmail());
        if (userRepository.existsByEmail(email)) {
            throw new BizException("Email already exists");
        }

        User user = new User();
        user.setEmail(email);
        user.setPasswordHash(passwordEncoder.encode(request.getPassword()));
        User.Role roleEnum = User.Role.valueOf(request.getRole().trim().toUpperCase());
        user.setRole(roleEnum);
        user.setFullName(request.getFullName());
        user.setPhone(request.getPhone());
        User savedUser = userRepository.save(user);
        return new RegisterUserResponse(
                savedUser.getId(),
                savedUser.getFullName(),
                savedUser.getEmail(),
                savedUser.getPhone(),
                savedUser.getRole(),
                savedUser.getStatus(),
                savedUser.getAvatarUrl(),
                savedUser.getCreatedAt()
        );
    }

    private String normalizeEmail(String email) {
        if (email == null) {
            return null;
        }
        return email.trim().toLowerCase(Locale.ROOT);
    }
}
