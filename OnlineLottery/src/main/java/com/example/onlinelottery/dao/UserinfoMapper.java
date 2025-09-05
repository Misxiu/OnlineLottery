package com.example.onlinelottery.dao;

import com.example.onlinelottery.model.Userinfo;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface UserinfoMapper {

    @Select("select * from user_info")
    List<Userinfo> getUserList();

    @Insert("insert into user_info values(#{user_id},#{username},#{password},#{e_mail}" +
            ",#{role_id},#{creat_time},#{status})")
    Integer addUser(Userinfo user_info);

}
