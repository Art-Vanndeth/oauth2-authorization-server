package dev.dcoder.authorizationserver.features.emailverification;


import dev.dcoder.authorizationserver.domain.EmailVerificationToken;
import dev.dcoder.authorizationserver.domain.User;
import dev.dcoder.authorizationserver.features.emailverification.dto.EmailVerifyRequest;

public interface EmailVerificationTokenService {

    void verify(EmailVerifyRequest emailVerifyRequest);

    boolean isUsersToken(EmailVerificationToken token, User user);

    boolean isTokenInDb(EmailVerificationToken token, String tokenToVerify);

    void generate(User user);

    boolean isExpired(EmailVerificationToken token);

    void resend(String username);

}
