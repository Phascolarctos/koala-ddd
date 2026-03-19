package top.monkeyans.ddd.domain.model;

import top.monkeyans.ddd.domain.vo.AccountCredentials;
import top.monkeyans.ddd.domain.vo.AuditInfo;
import top.monkeyans.ddd.domain.vo.UserProfile;

import java.util.Objects;

public class UserInfo {
    private String userName;
    private UserProfile userProfile;
    private AccountCredentials accountCredentials;
    private AuditInfo auditInfo;

    private UserInfo(String userName, UserProfile profile, AccountCredentials credentials, AuditInfo auditInfo) {
        this.userName = Objects.requireNonNull(userName);
        this.userProfile = Objects.requireNonNull(profile);
        this.accountCredentials = Objects.requireNonNull(credentials);
        this.auditInfo = Objects.requireNonNull(auditInfo);
    }

    public static UserInfo write(String userName, UserProfile profile, AccountCredentials credentials, AuditInfo auditInfo) {
        // 校验 生成 初始化参数状态
        return new UserInfo(userName, profile, credentials, auditInfo);
    }

}
