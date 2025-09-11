package dev.dcoder.authorizationserver.features.subscriber.dto;

import dev.dcoder.authorizationserver.features.user.dto.UserResponse;

public record SubscriberResponse(
        UserResponse user
) {
}
