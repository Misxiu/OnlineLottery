package com.example.onlinelottery.model;

import lombok.Data;
import lombok.experimental.Accessors;

@Data
@Accessors(chain = true)
public class Userinfo {
    String userId;
    String username;
    String password;
    String eMail;
    String role_id;
    String creatTime;
    String status;
}
