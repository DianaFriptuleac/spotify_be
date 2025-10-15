package dianafriptuleac.spotify_be.entities;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import dianafriptuleac.spotify_be.enums.UserRole;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "users")
@Setter
@Getter
@NoArgsConstructor
/**
 * User entity usata per l'autenticazione.
 *
 * @JsonIgnoreProperties:
 * - Evita che campi sensibili o interni (password, role, authorities, ecc.)
 *   vengano serializzati nelle risposte JSON.
 * - Ignora questi campi anche in deserializzazione (se arrivano nel payload
 *   vengono scartati), così non possono essere impostati dal client.
 *
 * Se si vuole permettere la deserializzazione ma non la serializzazione di
 * un campo specifico (es. password), va usato @JsonIgnoreProperties(value="password", allowSetters=true)
 * oppure @JsonIgnore sul campo.
 */
@JsonIgnoreProperties({"password", "role", "accountNonLocked", "credentialsNonExpired",
        "accountNonExpired", "authorities", "enabled"})

/**
 * Entity utente integrata con Spring Security.
 *
 * Implements UserDetails permettere a Spring:
 * - di leggere credenziali (getUsername/getPassword),
 * - di ottenere i ruoli/autorizzazioni (getAuthorities),
 * - di verificare lo stato dell'account (isAccountNonExpired/Locked/CredentialsNonExpired/Enabled).
 *
 * * getPassword deve restituire l'HASH, non la password in chiaro.
 */
public class User implements UserDetails {
    @Getter
    @Id
    @GeneratedValue
    @Setter(AccessLevel.NONE)
    private UUID id;

    private String name;
    private String surname;
    @Column(unique = true, nullable = false)
    private String email;
    private String password;
    private String avatar;

    @Enumerated(EnumType.STRING)
    private UserRole role;

    public User(String name, String surname, String email, String password, String avatar) {

        this.name = name;
        this.surname = surname;
        this.email = email;
        this.password = password;
        this.avatar = avatar;
        this.role = UserRole.USER;
    }

    @Override
    public String toString() {
        return "User{" +
                "name='" + name + '\'' +
                ", surname='" + surname + '\'' +
                ", email='" + email + '\'' +
                ", password='" + password + '\'' +
                ", avatar='" + avatar + '\'' +
                ", role='" + role + '\'' +
                '}';
    }


    /**
     * Restituisce le authorities (ruoli) dell'utente per Spring Security.
     * Spring si aspetta il prefisso "ROLE_" nei nomi dei ruoli (convention).
     * Esempio: se role = USER → authority = "ROLE_USER".
     * Queste authorities vengono usate nell'autorizzazione (hasRole/hasAuthority).
     */
    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of(new SimpleGrantedAuthority("ROLE_" + this.role.name()));
    }

    @Override
    public String getUsername() {
        return this.email;
    }

    @Override
    public String getPassword() {
        return password;
    }

    @com.fasterxml.jackson.annotation.JsonIgnore
    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @com.fasterxml.jackson.annotation.JsonIgnore
    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    @com.fasterxml.jackson.annotation.JsonIgnore
    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @com.fasterxml.jackson.annotation.JsonIgnore
    @Override
    public boolean isEnabled() {
        return true;
    }

}
