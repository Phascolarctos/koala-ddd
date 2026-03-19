package top.monkeyans.ddd.domain.vo;

import top.monkeyans.ddd.domain.exception.DomainErrorCode;
import top.monkeyans.ddd.domain.exception.DomainException;

public record AccountCredentials(String userName, String password) {
    public AccountCredentials {
        if (userName == null || userName.isBlank()) {
            throw new DomainException(DomainErrorCode.ACCOUNT_CREDENTIALS_INVALID, userName, password);
        }
        // 校验密码长度
    }
}
