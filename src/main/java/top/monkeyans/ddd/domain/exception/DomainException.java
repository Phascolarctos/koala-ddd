package top.monkeyans.ddd.domain.exception;

public class DomainException extends RuntimeException {
    private final DomainErrorCode domainErrorCode;


    public DomainException(DomainErrorCode domainErrorCode) {
        super(domainErrorCode.description());
        this.domainErrorCode = domainErrorCode;
    }

    public DomainException(DomainErrorCode domainErrorCode, Object... args) {
        super(String.format(domainErrorCode.description(), args));
        this.domainErrorCode = domainErrorCode;
    }

    public DomainErrorCode getErrorCode() {
        return domainErrorCode;
    }

    /**
     * Do not fill in the stack trace
     */
    @Override
    public synchronized Throwable fillInStackTrace() {
        return this;
    }
}
