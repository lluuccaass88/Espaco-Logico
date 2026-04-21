package app.tcc.service;

import app.tcc.dto.LoginRequestDTO;
import app.tcc.dto.LoginResponseDTO;
import app.tcc.dto.RegisterRequestDTO;
import app.tcc.entity.UserEntity;
import app.tcc.enums.Role;
import app.tcc.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.Optional;

@Slf4j
@Service
@RequiredArgsConstructor
public class UserService {

  private final TokenService tokenService;

  private final UserRepository userRepository;

  private final PasswordEncoder passwordEncoder;

  public RegisterRequestDTO register(RegisterRequestDTO dto) {

    if (getUserByEmail(dto.email()).isPresent()) {
      throw new ResponseStatusException(HttpStatus.CONFLICT, "Email já cadastrado");
    }

    UserEntity user = UserEntity.builder()
        .email(dto.email())
        .password(passwordEncoder.encode(dto.password()))
        .name(dto.name())
        .role(dto.role().codigo)
        .currentLevel(0)
        .build();

    UserEntity userEntitySaved = userRepository.save(user);

    return RegisterRequestDTO.builder()
        .email(userEntitySaved.getEmail())
        .name(userEntitySaved.getName())
        .role(Role.valueOfCodigo(userEntitySaved.getRole()))
        .build();
  }

  public LoginResponseDTO login(LoginRequestDTO dto) {
    UserEntity user = getUserByEmail(dto.email())
        .orElseThrow(() -> new ResponseStatusException(
            HttpStatus.UNAUTHORIZED, "Credenciais inválidas"
        ));

    if (!passwordEncoder.matches(dto.password(), user.getPassword())) {
      throw new ResponseStatusException(
          HttpStatus.UNAUTHORIZED, "Credenciais inválidas"
      );
    }

    String token = tokenService.generateToken(user);
    return new LoginResponseDTO(token, user.getName());
  }

  private Optional<UserEntity> getUserByEmail(String email) {
    return userRepository.findByEmail(email);
  }

}