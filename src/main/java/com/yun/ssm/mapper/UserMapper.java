package com.yun.ssm.mapper;


import com.yun.ssm.domain.User;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface UserMapper {


    @Select("select * from user where id = #{i}")
    User selectById(int i);
}




