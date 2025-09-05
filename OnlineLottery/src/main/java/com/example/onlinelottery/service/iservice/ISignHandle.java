package com.example.onlinelottery.service.iservice;

import com.example.onlinelottery.msg.SignMsg;

import javax.servlet.http.HttpServletRequest;
import java.util.Map;

public interface ISignHandle {

    SignMsg registerHandle(String phone, String verifycode);

    SignMsg loginHandle(HttpServletRequest request);

    SignMsg modifypwdHandle(Integer id, String pwd, String email);

    SignMsg registerHandleByJson(Map<String, String> paramJson);

    SignMsg loginByJson(String username, String password);
}
