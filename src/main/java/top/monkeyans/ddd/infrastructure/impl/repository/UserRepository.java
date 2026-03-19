package top.monkeyans.ddd.infrastructure.impl.repository;

import top.monkeyans.ddd.domain.entity.User;

public interface UserRepository {
    User save(User user);

    User findUserById(Integer id);

    boolean existsByUserName(String userName);
}
