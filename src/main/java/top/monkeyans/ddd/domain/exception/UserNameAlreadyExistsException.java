package top.monkeyans.ddd.domain.exception;

public class UserNameAlreadyExistsException extends DomainException {
    public UserNameAlreadyExistsException(String message) {
        super(DomainErrorCode.USER_ALREADY_EXISTS, message);
    }
}
