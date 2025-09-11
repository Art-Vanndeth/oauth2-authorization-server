package dev.dcoder.authorizationserver.features.subscriber;

import dev.dcoder.authorizationserver.domain.Subscriber;
import dev.dcoder.authorizationserver.features.subscriber.dto.SubscriberResponse;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface SubscriberMapper {

    SubscriberResponse toSubscriberResponse(Subscriber subscriber);

}
