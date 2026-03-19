package top.monkeyans.ddd.application.dto;

import top.monkeyans.ddd.domain.entity.User;

import java.time.LocalDateTime;

public record UserDto(String userName, String passWord, String email, String nickName, LocalDateTime createTime,
                      LocalDateTime updateTime) {
    public UserDto {
        if (userName == null || passWord == null) {
            throw new IllegalArgumentException("用户名、密码、邮箱、昵称不能为空");
        }
    }

    public static User of(UserDto userDto) {
        return new User(userDto.userName, userDto.passWord, userDto.email, userDto.nickName, userDto.createTime, userDto.updateTime);
    }
//    public static UserView of(){
//
//    }


}
