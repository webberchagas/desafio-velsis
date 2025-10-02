package br.com.velsis.tech_challenge.controllers.dtos;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonInclude;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;

import java.time.LocalDate;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Schema(description = "Request body for updating user information")
public record UserRequestDTO(
        @NotEmpty
        @Schema(description = "User full name", example = "John Doe")
        String name,

        @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd/MM/yyyy")
        @Schema(description = "User date of birth", example = "13/10/1985", defaultValue = "13/10/1985")
        LocalDate birthDate,

        @NotEmpty
        @Pattern(regexp = "^([0-9]{2}[\\.]?[0-9]{3}[\\.]?[0-9]{3}[\\/]?[0-9]{4}[-]?[0-9]{2})|([0-9]{3}[\\.]?[0-9]{3}[\\.]?[0-9]{3}[-]?[0-9]{2})", message = "CPF provided is not valid")
        @Schema(description = "User CPF (11 digits)", example = "123.456.789-09")
        String document,

        @NotEmpty
        @Schema(description = "User street name", example = "Av. Paulista")
        String addressLine,

        @NotEmpty
        @Schema(description = "User address number", example = "123")
        String addressNumber,

        @NotEmpty
        @Schema(description = "User city", example = "São Paulo")
        String city,

        @NotEmpty
        @Schema(description = "User state", example = "SP")
        String state,

        @NotEmpty
        @Schema(description = "User zip code)", example = "81110-100")
        String zipCode
) {
}
