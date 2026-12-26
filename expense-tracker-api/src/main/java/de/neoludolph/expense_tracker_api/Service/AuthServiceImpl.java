package de.neoludolph.expense_tracker_api.Service;

import de.neoludolph.expense_tracker_api.Config.SecurityConfig;
import de.neoludolph.expense_tracker_api.Dto.RegisterRequest;
import de.neoludolph.expense_tracker_api.Exception.EmailAlreadyExistsException;
import de.neoludolph.expense_tracker_api.Model.Role;
import de.neoludolph.expense_tracker_api.Model.User;
import de.neoludolph.expense_tracker_api.Repository.UserRepository;
import org.springframework.context.annotation.Primary;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service("standardAuthService")
@Primary
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthServiceImpl(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public boolean emailExists(String email) {
        return userRepository.existsByEmail(email);
    }

    @Override
    public void register(RegisterRequest registerRequest) { 
        boolean emailExists = emailExists(registerRequest.email());
        if (emailExists) {
            throw new EmailAlreadyExistsException("Email already exists!");
        }
        String hashedPassword = passwordEncoder.encode(registerRequest.password());
        User user = new User(registerRequest.email(), hashedPassword, Role.USER);
        userRepository.save(user);
    }
}
