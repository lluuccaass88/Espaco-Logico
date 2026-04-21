package app.tcc.controller;

import app.tcc.dto.LoginRequestDTO;
import app.tcc.dto.LoginResponseDTO;
import app.tcc.dto.RegisterRequestDTO;
import app.tcc.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

  private final UserService userService;

  @PostMapping("/register")
  public ResponseEntity<RegisterRequestDTO> register(
      @RequestBody @Valid RegisterRequestDTO dto) {

    return ResponseEntity.status(201).body(userService.register(dto));
  }

  @PostMapping("/login")
  public ResponseEntity<LoginResponseDTO> login(
      @RequestBody @Valid LoginRequestDTO dto) {
    return ResponseEntity.ok(userService.login(dto));
  }
}
