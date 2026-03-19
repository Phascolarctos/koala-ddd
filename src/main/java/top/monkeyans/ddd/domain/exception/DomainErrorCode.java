package top.monkeyans.ddd.domain.exception;

public enum DomainErrorCode {
    USER_ALREADY_EXISTS("用户已存在"),
    INSUFFICIENT_BALANCE("余额不足"),
    ORDER_STATUS_INVALID("订单状态不合法"),
    EMAIL_FORMAT_INVALID("邮箱格式不正确: %s"),
    ACCOUNT_CREDENTIALS_INVALID("账户不合法: %s");

    private final String description;

    DomainErrorCode(String description) {
        this.description = description;
    }

    public String description() {
        return description;
    }
}
