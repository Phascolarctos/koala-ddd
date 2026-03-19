package top.monkeyans.ddd.domain.service;

import top.monkeyans.ddd.domain.entity.User;

public interface UserDomainService {
    User register(String userName, String passWord);
}
