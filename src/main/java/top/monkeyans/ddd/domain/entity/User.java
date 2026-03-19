package top.monkeyans.ddd.domain.entity;

import top.monkeyans.ddd.domain.service.PasswordEncoder;
import top.monkeyans.ddd.domain.vo.AccountCredentials;
import top.monkeyans.ddd.domain.vo.AuditInfo;
import top.monkeyans.ddd.domain.vo.UserProfile;

import java.time.LocalDateTime;

public class User {
    private String userName;
    private String passWord;
    private UserProfile userProfile;
    private AccountCredentials accountCredentials;
    private AuditInfo auditInfo;

    public User(String userName, String passWord) {
        this.userName = userName;
        this.passWord = passWord;
    }

    public User(String userName, String passWord, String email, String nickName, LocalDateTime createTime, LocalDateTime updateTime) {
        this.userName = userName;
        this.passWord = passWord;
        this.userProfile = new UserProfile(nickName, email);
        this.auditInfo = new AuditInfo(createTime, updateTime);
    }

    public void changePassword(String newPassWord, PasswordEncoder passwordEncoder) {
        this.passWord = passwordEncoder.encode(newPassWord);
    }

}
