package dianafriptuleac.spotify_be.payloads;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;

public record UserLoginDTO(@NotEmpty(message = "Email is a required field")
                           @Email(message = "Invalid email")
                           String email,

                           @NotEmpty(message = "Password is a required field")
                           @Size(min = 4, message = "Password must be at least 4 characters long")
                           String password) {
}
