package dianafriptuleac.spotify_be.controllers;

import dianafriptuleac.spotify_be.entities.User;
import dianafriptuleac.spotify_be.exceptions.BadRequestException;
import dianafriptuleac.spotify_be.payloads.NewUserDTO;
import dianafriptuleac.spotify_be.payloads.UserLoginDTO;
import dianafriptuleac.spotify_be.payloads.UserLoginResponseDTO;
import dianafriptuleac.spotify_be.services.AuthService;
import dianafriptuleac.spotify_be.services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.stream.Collectors;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private AuthService authService;

    @Autowired
    private UserService userService;

    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
    public User register(@RequestBody @Validated NewUserDTO body, BindingResult validatioResult) {

        if (validatioResult.hasErrors()) {
            String msg = validatioResult.getAllErrors().stream().map(objectError -> objectError.getDefaultMessage())
                    .collect(Collectors.joining(". "));
            throw new BadRequestException("Payload error " + msg);
        }
        return this.userService.save(body);

    }

    @PostMapping("/login")
    public UserLoginResponseDTO login(@RequestBody UserLoginDTO body) {
        return this.authService.checkAllCredentialsAndToken(body);
    }
}