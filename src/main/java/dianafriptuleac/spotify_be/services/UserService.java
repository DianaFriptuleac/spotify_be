package dianafriptuleac.spotify_be.services;

import com.cloudinary.Cloudinary;
import dianafriptuleac.spotify_be.entities.User;
import dianafriptuleac.spotify_be.exceptions.BadRequestException;
import dianafriptuleac.spotify_be.exceptions.NotFoundException;
import dianafriptuleac.spotify_be.payloads.NewUserDTO;
import dianafriptuleac.spotify_be.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder bcrypt;

    @Autowired
    private Cloudinary cloudinary;

    public User save(NewUserDTO body) {
        this.userRepository.findByEmail(body.email()).ifPresent(
                user -> {
                    throw new BadRequestException("Email " + body.email() + " already used.");
                }
        );
        User newUser = new User(body.name(), body.surname(), body.email(), bcrypt.encode(body.password()),
                "https://ui-avatars.com/api/?name=" + body.name() + "+" + body.surname());
        return this.userRepository.save(newUser);
    }


    public User findByEmail(String email) {
        return this.userRepository.findByEmail(email).orElseThrow(() ->
                new NotFoundException("User with email " + email + " not found."));
    }
}
