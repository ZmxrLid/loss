package com.zmxrlid.loss.mapper;

import com.zmxrlid.loss.entity.Loss;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * <p>
 *  Mapper 接口
 * </p>
 *
 * @author 惜喃
 * @since 2025-09-09
 */
@Mapper
public interface LossMapper extends BaseMapper<Loss> {

    @Select("SELECT * FROM loss ORDER BY loss_date LIMIT 7")
    List<Loss> week();

    @Select("SELECT * FROM loss WHERE YEAR(loss_date) = YEAR(CURDATE())  AND MONTH(loss_date) = MONTH(CURDATE())")
    List<Loss> month();

    @Select("SELECT * FROM loss WHERE YEAR(loss_date) = YEAR(CURDATE())")
    List<Loss> year();

}
