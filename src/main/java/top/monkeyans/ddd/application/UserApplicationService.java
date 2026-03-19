package top.monkeyans.ddd.application;

import top.monkeyans.ddd.application.dto.UserDto;
import top.monkeyans.ddd.domain.entity.User;
import top.monkeyans.ddd.domain.service.UserDomainService;
import top.monkeyans.ddd.infrastructure.impl.repository.UserRepository;

public class UserApplicationService {
    private final UserDomainService userDomainService;
    private final UserRepository userRepository;

    public UserApplicationService(UserDomainService userDomainService, UserRepository userRepository) {
        this.userDomainService = userDomainService;
        this.userRepository = userRepository;
    }

    public void register(UserDto userDto) {
        User user = userDomainService.register(userDto.userName(), userDto.passWord());
        // send msg
        return;
    }

}
