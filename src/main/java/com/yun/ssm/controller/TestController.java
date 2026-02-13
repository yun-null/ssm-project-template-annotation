package com.yun.ssm.controller;

import com.yun.ssm.service.TestService;
import com.yun.ssm.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@RequestMapping("/test")
@Controller
@ResponseBody
@RequiredArgsConstructor
public class TestController {

    private final TestService testService;

    private final UserService userService;

    @GetMapping("/get")
    public String testPrint() {

        return testService.testPrint();
    }


    @GetMapping("/user")
    public String getUser() {
        return userService.getUser();
    }
}
