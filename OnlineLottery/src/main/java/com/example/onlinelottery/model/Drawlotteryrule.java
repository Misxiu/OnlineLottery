package com.example.onlinelottery.model;

import lombok.Data;
import lombok.experimental.Accessors;

import java.util.Date;

@Data
@Accessors(chain = true)
public class Drawlotteryrule {
    String drawId;
    String person_source;
    String awards;
    String prize;
    Integer quantity;
    String model;
    Date creatTime;
    Date updateTime;
    String status;
}
