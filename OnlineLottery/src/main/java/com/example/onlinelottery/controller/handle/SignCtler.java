package com.example.onlinelottery.controller.handle;

import com.example.onlinelottery.model.UserMgr;
import com.example.onlinelottery.msg.SignMsg;
import com.example.onlinelottery.service.serviceimpl.SignHandleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;

import javax.servlet.http.HttpServletRequest;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

@Controller
public class SignCtler {
    @Autowired
    private SignHandleService signHandleService;
    private SignMsg signMsg;

    @RequestMapping(value = "login-handle", method = RequestMethod.GET)
    String loginHandle(HttpServletRequest request, Model model) {
        signMsg = signHandleService.loginHandle(request);
        model.addAttribute("msg", signMsg.toString());
        String ret = null;
        if (signMsg.equals(SignMsg.PASSWORD_WRONG)) {
            ret = new String("Login");
        } else if (signMsg.equals(SignMsg.FIRST_LOGIN)) {
            ret = new String("FirstLogin");
        } else if (signMsg.equals(SignMsg.PHONE_NOEXIST)) {
            ret = new String("Register");
        } else if (signMsg.equals(SignMsg.LOGIN_SUCC)) {
            UserMgr userMgr = (UserMgr) request.getSession().getAttribute("usermgr");
            model.addAttribute("phone", userMgr.getPhone());
            ret = new String("Index");
        } else {
            //TODO exception page
        }
        return ret;
    }

    @RequestMapping(value = "usermgr", method = RequestMethod.POST)
    String registerHandle(HttpServletRequest request, Model model) {
        String phone = new String((request.getParameter("phone"))
                .getBytes(StandardCharsets.ISO_8859_1), StandardCharsets.UTF_8);
        String verifycode = new String((request.getParameter("verifycode"))
                .getBytes(StandardCharsets.ISO_8859_1), StandardCharsets.UTF_8);
        signMsg = signHandleService.registerHandle(phone, verifycode);
        model.addAttribute("msg", signMsg.toString());
        if (signMsg.equals(SignMsg.REGISTER_SUCC)) {
            return "Login";
        } else if (signMsg.equals(SignMsg.PHONE_EXIST)) {
            return "Register";
        } else {
            //TODO exception page
            return null;
        }
    }

    @RequestMapping(value = "password", method = RequestMethod.PUT)
    String modifyHandle(HttpServletRequest request, Model model) {
        StringBuffer ver11 = (StringBuffer) request.getSession().getAttribute("codes");
        String ver1 = ver11.toString();
        String pwd = new String((request.getParameter("pwd"))
                .getBytes(StandardCharsets.ISO_8859_1), StandardCharsets.UTF_8);
        String email = new String((request.getParameter("email"))
                .getBytes(StandardCharsets.ISO_8859_1), StandardCharsets.UTF_8);
        String ver2 = new String((request.getParameter("verify"))
                .getBytes(StandardCharsets.ISO_8859_1), StandardCharsets.UTF_8);
        UserMgr userMgr = (UserMgr) request.getSession().getAttribute("usermgr");
        Integer id = userMgr.getId();
        if (!ver1.equals(ver2)) {
            signMsg = SignMsg.VERIFY_WRONG;
            model.addAttribute("msg", signMsg.toString());

        } else {
            signMsg = signHandleService.modifypwdHandle(id, pwd, email);
            model.addAttribute("msg", signMsg.toString());
        }
        if (signMsg.equals(SignMsg.VERIFY_WRONG)) {
            return "FirstLogin";
        } else if (signMsg.equals(SignMsg.MODIFYPWD_SUCC)) {
            return "Login";
        } else {
            //TODO exception
            return null;
        }
    }

    @ResponseBody
    @RequestMapping(value = "register", method = RequestMethod.POST)
    Map<String, String> registerByJson(HttpServletRequest request) {
        String username = new String((request.getParameter("username"))
                .getBytes(StandardCharsets.ISO_8859_1), StandardCharsets.UTF_8);

        String password = new String((request.getParameter("password"))
                .getBytes(StandardCharsets.ISO_8859_1), StandardCharsets.UTF_8);

        String e_mail = new String((request.getParameter("e_mail"))
                .getBytes(StandardCharsets.ISO_8859_1), StandardCharsets.UTF_8);

        String role_id = new String((request.getParameter("role_id"))
                .getBytes(StandardCharsets.ISO_8859_1), StandardCharsets.UTF_8);

        Map<String, String> map = new HashMap<>();
        if (Objects.isNull(username) || Objects.isNull(e_mail) || Objects.isNull(role_id)) {
            map.put("code", "400");
            map.put("msg", "参数错误");
            return map;
        }

        map.put("username", username);
        map.put("password", password);
        map.put("e_mail", e_mail);
        map.put("role_id", role_id);
        signMsg = signHandleService.registerHandleByJson(map);
        if (signMsg.equals(SignMsg.PHONE_EXIST)) {
            return new HashMap<>(Map.of("code", "400", "msg", "用户名已存在"));
        } else {
            return new HashMap<>(Map.of("code", "200", "msg", "注册成功"));
        }
    }

    @ResponseBody
    @RequestMapping(value = "login", method = RequestMethod.POST)
    Map<String, String> loginByJson(HttpServletRequest request) {
        String username = new String((request.getParameter("username"))
                .getBytes(StandardCharsets.ISO_8859_1), StandardCharsets.UTF_8);

        String password = new String((request.getParameter("password"))
                .getBytes(StandardCharsets.ISO_8859_1), StandardCharsets.UTF_8);

        signMsg = signHandleService.loginByJson(username, password);
        if (signMsg.equals(SignMsg.LOGIN_SUCC)) {
            return new HashMap<>(Map.of("code", "200", "msg", "登录成功"));
        } else if (signMsg.equals(SignMsg.PASSWORD_WRONG)) {
            return new HashMap<>(Map.of("code", "400", "msg", "密码错误"));
        } else {
            return new HashMap<>(Map.of("code", "400", "msg", "用户不存在"));
        }

    }
}
