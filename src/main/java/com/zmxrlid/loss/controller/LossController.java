package com.zmxrlid.loss.controller;


import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.zmxrlid.loss.entity.Loss;
import com.zmxrlid.loss.service.ILossService;
import io.swagger.models.auth.In;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * <p>
 *  前端控制器
 * </p>
 *
 * @author 惜喃
 * @since 2025-09-09
 */
@RestController
@RequestMapping("/loss")
public class LossController {

    @Resource
    private ILossService lossService;

    //http://localhost:6666/loss/add?date=2025-09-09&weight=102.20&tan=1&fei=1&yun=0&sleep=8.5
    @GetMapping("/add")
    public String add(String date, Double weight, Integer tan, Integer fei, Integer yun, Double sleep) {
        if (date == null || weight == null || tan == null || fei == null || yun == null || sleep == null) {
            return "参数错误";
        }
        if (lossService.getOne(new QueryWrapper<Loss>().eq("loss_date", date)) != null){
            return "该日期已存在";
        }
        Loss loss = new Loss();
        loss.setLossDate(date);
        loss.setLossWeight(weight);
        loss.setLossTan(tan);
        loss.setLossFei(fei);
        loss.setLossYun(yun);
        loss.setLossSleep(sleep);
        return lossService.save(loss) ? "添加成功" : "添加失败";
    }

    @GetMapping("/week")
    public Map<String,List<Loss>> week() {
        Map<String,List<Loss>> lossMap = new HashMap<>();
        lossMap.put("week",lossService.week());
        lossMap.put("month",lossService.month());
        lossMap.put("year",lossService.year());
        return lossMap;
    }

}

