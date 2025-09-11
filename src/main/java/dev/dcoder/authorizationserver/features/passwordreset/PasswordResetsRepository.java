package dev.dcoder.authorizationserver.features.passwordreset;

import dev.dcoder.authorizationserver.domain.PasswordResets;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface PasswordResetsRepository extends CrudRepository<PasswordResets, Long> {

    Optional<PasswordResets> findByToken(String token);
    
}
