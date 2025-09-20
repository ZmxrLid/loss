package com.zmxrlid.loss.service.impl;

import com.zmxrlid.loss.entity.Loss;
import com.zmxrlid.loss.mapper.LossMapper;
import com.zmxrlid.loss.service.ILossService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Collections;
import java.util.List;

/**
 * <p>
 *  服务实现类
 * </p>
 *
 * @author 惜喃
 * @since 2025-09-09
 */
@Service
public class LossServiceImpl extends ServiceImpl<LossMapper, Loss> implements ILossService {

    @Resource
    private LossMapper lossMapper;

    @Override
    public List<Loss> week() {
        return lossMapper.week();
    }

    @Override
    public List<Loss> month() {
        return lossMapper.month();
    }

    @Override
    public List<Loss> year() {
        return lossMapper.year();
    }
}
