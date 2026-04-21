package app.tcc.dto;

public record LoginResponseDTO(
        String token,
        String name
) {}