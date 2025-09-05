package com.example.onlinelottery.dao;

import com.example.onlinelottery.model.Drawlotteryrule;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface DrawlotteryruleMapper {
    @Select("select * from draw_lottery_rule")
    List<Drawlotteryrule> getDrawList();

    @Insert("insert into draw_lottery_rule values(#{draw_id},#{person_source},#{awards}," +
            "#{prize},#{quantity},#{model},#{creat_time},#{update_time},#{status})")
    void addDraw(Drawlotteryrule draw_lottery_rule);
}
