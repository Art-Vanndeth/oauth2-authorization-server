package dev.dcoder.authorizationserver.features.businessowner;

import dev.dcoder.authorizationserver.domain.BusinessOwner;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface BusinessOwnerRepository extends JpaRepository<BusinessOwner, Long> {

    Optional<BusinessOwner> findByUserIdAndUserIsEnabledTrue(Long userId);

    Optional<BusinessOwner> findByUserIdAndUserIsEnabledFalse(Long userId);

}
