package top.monkeyans.ddd.infrastructure.impl;

import top.monkeyans.ddd.domain.entity.User;
import top.monkeyans.ddd.infrastructure.impl.repository.UserRepository;

public class UserRepositoryImpl implements UserRepository {

    @Override
    public User save(User user) {
        return null;
    }

    @Override
    public User findUserById(Integer id) {
        return null;
    }

    @Override
    public boolean existsByUserName(String userName) {

        return true;
    }
}
