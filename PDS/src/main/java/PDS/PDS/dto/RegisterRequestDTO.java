package PDS.PDS.dto;

import java.time.LocalDate;

public record RegisterRequestDTO(String cpf, String password, String name, LocalDate dateOfBirth) {}
