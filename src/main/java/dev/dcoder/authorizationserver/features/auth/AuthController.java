package dev.dcoder.authorizationserver.features.auth;

import jakarta.validation.Valid;
import dev.dcoder.authorizationserver.base.BasedMessage;
import dev.dcoder.authorizationserver.features.auth.dto.*;
import dev.dcoder.authorizationserver.features.user.dto.UserBasicInfoRequest;
import dev.dcoder.authorizationserver.features.user.dto.UserResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping("/register/subscriber")
    UserResponse registerSubscriber(@Valid @RequestBody RegisterSubscriberRequest registerSubscriberRequest) {
        return authService.registerSubscriber(registerSubscriberRequest);
    }

    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping("/register/business-owner")
    UserResponse registerBusinessOwner(@Valid @RequestBody RegisterBusinessOwnerRequest registerBusinessOwnerRequest) {
        return authService.registerBusinessOwner(registerBusinessOwnerRequest);
    }

    /*@ResponseStatus(HttpStatus.CREATED)
    @PostMapping("/register")
    ResponseEntity<?> register(@Valid @RequestBody RegisterRequest registerRequest) {
        return ResponseEntity.ok(authService.register(registerRequest));
    }*/

    @PreAuthorize("hasAnyAuthority('SCOPE_USER', 'SCOPE_profile')")
    @GetMapping("/me")
    UserResponse findMe(Authentication authentication) {
        return authService.findMe(authentication);
    }

    @PreAuthorize("hasAnyAuthority('SCOPE_USER', 'SCOPE_profile')")
    @PutMapping("/me")
    UserResponse updateMeBasicInfo(Authentication authentication,
                                   @Valid @RequestBody UserBasicInfoRequest userBasicInfoRequest) {
        return authService.updateMeBasicInfo(authentication, userBasicInfoRequest);
    }

    @PreAuthorize("hasAnyAuthority('SCOPE_USER', 'SCOPE_profile')")
    @PutMapping("/me/change-password")
    BasedMessage changePassword(Authentication authentication,
                                @Valid @RequestBody ChangePasswordRequest changePasswordRequest) {
        authService.changePassword(authentication, changePasswordRequest);
        return new BasedMessage("Password has been changed");
    }

}
