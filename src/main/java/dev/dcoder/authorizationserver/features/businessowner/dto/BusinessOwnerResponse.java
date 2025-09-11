package dev.dcoder.authorizationserver.features.businessowner.dto;

import dev.dcoder.authorizationserver.features.user.dto.UserResponse;

public record BusinessOwnerResponse(
        UserResponse user
) {
}
