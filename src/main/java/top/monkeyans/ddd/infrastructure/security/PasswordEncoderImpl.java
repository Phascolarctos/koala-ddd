package top.monkeyans.ddd.infrastructure.security;

import top.monkeyans.ddd.domain.service.PasswordEncoder;

public class PasswordEncoderImpl implements PasswordEncoder {

    @Override
    public String encode(String password) {
        return "";
    }

    @Override
    public boolean matches(String password, String encodedPassword) {
        return false;
    }
}
