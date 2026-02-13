package com.yun.ssm.service.impl;

import com.yun.ssm.service.TestService;
import org.springframework.stereotype.Service;

@Service
public class TestServiceImpl implements TestService {


    @Override
    public String testPrint() {
        return "这是测试字符";
    }
}
