package dianafriptuleac.spotify_be.repositories;

import dianafriptuleac.spotify_be.entities.User;
import dianafriptuleac.spotify_be.enums.UserRole;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface UserRepository extends JpaRepository<User, UUID> {
    Optional<User> findByEmail(String email);

    User findByRole(UserRole role);
}
