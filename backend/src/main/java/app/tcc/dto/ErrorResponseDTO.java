package app.tcc.dto;

public record ErrorResponseDTO(
    int status,
    String message
) {}
