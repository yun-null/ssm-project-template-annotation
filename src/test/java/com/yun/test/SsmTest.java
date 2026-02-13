package com.yun.test;

import com.yun.ssm.config.SpringConfig;
import com.yun.ssm.service.UserService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.junit.jupiter.SpringJUnitConfig;

@SpringJUnitConfig(SpringConfig.class)
public class SsmTest {
    @Autowired
    UserService userService;



    @Test
    public void testGet(){
        String user = userService.getUser();
        System.out.println(user);
    }



}
