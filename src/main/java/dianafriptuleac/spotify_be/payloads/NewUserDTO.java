package dianafriptuleac.spotify_be.payloads;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;

public record NewUserDTO(
        @NotEmpty(message = "The name is required")
        @Size(min = 1, max = 30, message = "The name must be between 1 and 30 characters")
        String name,

        @NotEmpty(message = "The surname is required")
        @Size(min = 1, max = 30, message = "The surname must be between 1 and 30 characters")
        String surname,

        @NotEmpty(message = "The email is required")
        @Email(message = "Invalid email")
        String email,

        String password
) {
}
