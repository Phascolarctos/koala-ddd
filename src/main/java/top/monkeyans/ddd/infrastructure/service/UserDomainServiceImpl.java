package top.monkeyans.ddd.infrastructure.service;

import top.monkeyans.ddd.domain.entity.User;
import top.monkeyans.ddd.domain.exception.UserNameAlreadyExistsException;
import top.monkeyans.ddd.domain.service.PasswordEncoder;
import top.monkeyans.ddd.domain.service.UserDomainService;
import top.monkeyans.ddd.infrastructure.impl.repository.UserRepository;

public class UserDomainServiceImpl implements UserDomainService {
    private final UserRepository userRepository;

    private final PasswordEncoder passwordEncoder;

    public UserDomainServiceImpl(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public User register(String userName, String passWord) {
        if (userRepository.existsByUserName(userName)) {
            throw new UserNameAlreadyExistsException("用户名已存在:" + userName);
        }
        String encryptedPassword = passwordEncoder.encode(passWord);
        User user = new User(userName, encryptedPassword);
        return userRepository.save(user);
    }
}
