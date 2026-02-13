package com.yun.ssm.service.impl;

import com.yun.ssm.domain.User;
import com.yun.ssm.mapper.UserMapper;
import com.yun.ssm.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserMapper userMapper;


    @Override
    public String getUser() {
        User user = userMapper.selectById(1);

        return user.toString();
    }
}




