package top.monkeyans.ddd.domain.vo;

import top.monkeyans.ddd.domain.exception.DomainErrorCode;
import top.monkeyans.ddd.domain.exception.DomainException;

public record UserProfile(String nickName, String email) {
    public UserProfile {
        if (!email.contains("@")) {
            throw new DomainException(DomainErrorCode.EMAIL_FORMAT_INVALID, email);
        }
    }
}
