package dianafriptuleac.spotify_be.services;


import dianafriptuleac.spotify_be.entities.User;
import dianafriptuleac.spotify_be.exceptions.UnauthorizedException;
import dianafriptuleac.spotify_be.payloads.UserLoginDTO;
import dianafriptuleac.spotify_be.payloads.UserLoginResponseDTO;
import dianafriptuleac.spotify_be.tools.JWT;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {
    @Autowired
    private UserService userService;

    @Autowired
    private JWT jwt;

    @Autowired
    private PasswordEncoder bcrypt;

    public UserLoginResponseDTO checkAllCredentialsAndToken(UserLoginDTO body) {
        User userFound = this.userService.findByEmail(body.email());
        if (bcrypt.matches(body.password(), userFound.getPassword())) {
            String accessToken = jwt.createToken(userFound);
            return new UserLoginResponseDTO(
                    accessToken,
                    userFound.getId(),
                    userFound.getName(),
                    userFound.getSurname(),
                    userFound.getEmail(),
                    userFound.getAvatar()
            );
        } else {
            throw new UnauthorizedException("Incorrect user credentials");
        }
    }
}
