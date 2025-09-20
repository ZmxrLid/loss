package com.zmxrlid.loss.service;

import com.zmxrlid.loss.entity.Loss;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author 惜喃
 * @since 2025-09-09
 */
public interface ILossService extends IService<Loss> {

    List<Loss> week();

    List<Loss> month();

    List<Loss> year();
}
