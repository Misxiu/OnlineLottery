package com.example.onlinelottery.service.serviceimpl;

import com.example.onlinelottery.dao.DrawlotteryruleMapper;
import com.example.onlinelottery.dao.SchemaMapper;
import com.example.onlinelottery.dao.UserMgrMapper;
import com.example.onlinelottery.model.Drawlotteryrule;
import com.example.onlinelottery.model.Schema;
import com.example.onlinelottery.msg.TransMsg;
import com.example.onlinelottery.service.iservice.ISchemaHandle;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class SchemaHandleService implements ISchemaHandle {
    @Autowired
    private UserMgrMapper userMgrMapper;

    @Autowired
    private SchemaMapper schemaMapper;

    @Autowired
    private DrawlotteryruleMapper drawlotteryruleMapper;

    @Override
    public TransMsg saveSchema(String name, String schemaname, String humansel, String schemasel) {
        Schema lotterySchema = new Schema();
        lotterySchema.setUsermgrname(name);
        lotterySchema.setSchemaname(schemaname);
        lotterySchema.setHumansel(humansel);
        lotterySchema.setSchemasel(schemasel);

        List<Schema> schemaList = schemaMapper.getSchemaList();
        for (var sc : schemaList) {
            if (sc.getSchemaname().equals(schemaname)) {
                return TransMsg.ADDSCHEMA_FAIL;
            }
        }

        schemaMapper.addSchema(lotterySchema);
        return TransMsg.ADDSCHEMA_SUCC;
    }

    @Override
    public TransMsg deleteSchema(String schemaname) {
        schemaMapper.deleteSchema(schemaname);
        return TransMsg.DELETESCHEMA_SUCC;
    }

    @Override
    public List<Schema> getSchemaList() {
        return schemaMapper.getSchemaList();
    }

    @Override
    public TransMsg setAppSchema(Integer id, String schemaname) {
        userMgrMapper.setAppSchemaById(id, schemaname);
        return TransMsg.SETSCHEMA_SUCC;
    }

    @Override
    public Schema getAppSchema(Integer id) {
        String name = userMgrMapper.getAppSchemaById(id);
        if (name == null) {
            return null;
        }
        return schemaMapper.getSchemaByName(name);
    }

    @Override
    public TransMsg addDraw(Map<String, String> paramJson) {
        Drawlotteryrule drawLotteryRule_in = new Drawlotteryrule();
        drawLotteryRule_in.setPerson_source(paramJson.get("person_source")).setAwards(paramJson.get("awards"))
                .setPrize(paramJson.get("prize")).setQuantity(Integer.valueOf(paramJson.get("quantity")))
                .setModel(paramJson.get("model")).setStatus("1");

        List<Drawlotteryrule> draw_lottery_rules = drawlotteryruleMapper.getDrawList();

        int id = 0;
        boolean id_increment_flg = true;
        for (var drawtmp : draw_lottery_rules) {
            if (id_increment_flg) {
                id++;
                if (Integer.parseInt(drawtmp.getDrawId()) != id) {
                    id_increment_flg = false;
                }
            }
        }
        if (id_increment_flg) {
            id++;
        }
        drawLotteryRule_in.setDrawId(String.valueOf(id));

        drawlotteryruleMapper.addDraw(drawLotteryRule_in);

        return TransMsg.ADDSCHEMA_SUCC;
    }
}

