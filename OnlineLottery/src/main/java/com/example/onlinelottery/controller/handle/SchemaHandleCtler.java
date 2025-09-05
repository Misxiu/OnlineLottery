package com.example.onlinelottery.controller.handle;

import com.example.onlinelottery.model.UserMgr;
import com.example.onlinelottery.msg.TransMsg;
import com.example.onlinelottery.service.iservice.ISchemaHandle;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;

import javax.servlet.http.HttpServletRequest;
import java.io.UnsupportedEncodingException;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;

@Controller
public class SchemaHandleCtler {

    @Autowired
    private ISchemaHandle schemaHandle;

    private TransMsg transMsg;

    @RequestMapping(value = "schema", method = RequestMethod.POST)
    String addSchema(HttpServletRequest request, Model model) throws UnsupportedEncodingException {
        request.setCharacterEncoding("UTF-8");
        String schemaname = request.getParameter("schemaname");
        String human = request.getParameter("human");
        String schema = request.getParameter("schema");
        UserMgr userMgr = (UserMgr) request.getSession().getAttribute("usermgr");
        transMsg = schemaHandle.saveSchema(userMgr.getPhone(), schemaname, human, schema);
        model.addAttribute("msg", transMsg.toString());
        model.addAttribute("data", schemaHandle.getSchemaList());
        return "Schema";
    }

    @RequestMapping(value = "schema", method = RequestMethod.DELETE)
    String deleteSchema(HttpServletRequest request, Model model) throws UnsupportedEncodingException {
        request.setCharacterEncoding("UTF-8");
        String schemaname = request.getParameter("schemaname");
        transMsg = schemaHandle.deleteSchema(schemaname);
        model.addAttribute("msg", transMsg.toString());
        model.addAttribute("data", schemaHandle.getSchemaList());
        return "Schema";
    }

    @RequestMapping(value = "schema", method = RequestMethod.PUT)
    String applySchema(HttpServletRequest request, Model model) throws UnsupportedEncodingException {
        request.setCharacterEncoding("UTF-8");
        String schemaname = request.getParameter("schemaname");
        UserMgr userMgr = (UserMgr) request.getSession().getAttribute("usermgr");
        transMsg = schemaHandle.setAppSchema(userMgr.getId(), schemaname);
        model.addAttribute("msg", transMsg.toString());
        model.addAttribute("data", schemaHandle.getSchemaList());
        return "Schema";
    }

    @ResponseBody
    @RequestMapping(value = "draw", method = RequestMethod.POST)
    Map<String, String> addDraw(HttpServletRequest request) {
        String person_source = new String((request.getParameter("person_source"))
                .getBytes(StandardCharsets.ISO_8859_1), StandardCharsets.UTF_8);

        String awards = new String((request.getParameter("awards"))
                .getBytes(StandardCharsets.ISO_8859_1), StandardCharsets.UTF_8);

        String prize = new String((request.getParameter("prize"))
                .getBytes(StandardCharsets.ISO_8859_1), StandardCharsets.UTF_8);

        String quantity = new String((request.getParameter("quantity"))
                .getBytes(StandardCharsets.ISO_8859_1), StandardCharsets.UTF_8);

        String model = new String((request.getParameter("model"))
                .getBytes(StandardCharsets.ISO_8859_1), StandardCharsets.UTF_8);

        Map<String, String> map = new HashMap<>(Map.of("person_source", person_source, "awards", awards,
                "prize", prize, "quantity", quantity, "model", model));

        transMsg = schemaHandle.addDraw(map);

        return new HashMap<>(Map.of("code", "200", "msg", "增加模式成功"));
    }
}
