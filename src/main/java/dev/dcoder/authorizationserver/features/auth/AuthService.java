package dev.dcoder.authorizationserver.features.auth;

import dev.dcoder.authorizationserver.features.auth.dto.*;
import dev.dcoder.authorizationserver.features.user.dto.UserBasicInfoRequest;
import dev.dcoder.authorizationserver.features.user.dto.UserResponse;
import org.springframework.security.core.Authentication;

public interface AuthService {

	UserResponse registerSubscriber(RegisterSubscriberRequest registerSubscriberRequest);

	UserResponse registerBusinessOwner(RegisterBusinessOwnerRequest registerBusinessOwnerRequest);

	UserResponse register(RegisterRequest registerRequest);

	UserResponse findMe(Authentication authentication);

	UserResponse updateMeBasicInfo(Authentication authentication, UserBasicInfoRequest userBasicInfoRequest);

	void changePassword(Authentication authentication, ChangePasswordRequest changePasswordRequest);

	void isNotAuthenticated(Authentication authentication);

}
