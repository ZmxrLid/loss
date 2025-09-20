package com.zmxrlid.loss.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import java.io.Serializable;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Getter;
import lombok.Setter;

/**
 * <p>
 * 
 * </p>
 *
 * @author 惜喃
 * @since 2025-09-09
 */
@Getter
@Setter
  @ApiModel(value = "Loss对象", description = "")
public class Loss implements Serializable {

    private static final long serialVersionUID = 1L;

      @TableId(value = "loss_id", type = IdType.AUTO)
      private Integer lossId;

      private String lossDate;

    private Double lossWeight;

    private Integer lossTan;

    private Integer lossFei;

    private Integer lossYun;

    private Double lossSleep;


}
