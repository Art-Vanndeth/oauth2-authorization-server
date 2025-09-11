package dev.dcoder.authorizationserver.features.subscriber;

import dev.dcoder.authorizationserver.domain.Subscriber;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface SubscriberRepository extends JpaRepository<Subscriber, Long> {

    Optional<Subscriber> findByUserIdAndUserIsEnabledTrue(Long userId);

    Optional<Subscriber> findByUserIdAndUserIsEnabledFalse(Long userId);

}
