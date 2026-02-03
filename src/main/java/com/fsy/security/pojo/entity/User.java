package com.fsy.security.pojo.entity;

import com.baomidou.mybatisplus.annotation.TableId;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.Date;

/**
 * @Description TODO
 * @Author fsy
 * @Date 2024/6/26 15:01
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class User implements Serializable {

    private static final long serialVersionUID = -40356785423868312L;
    
    /**
    * 主键
    */
    @TableId
    private Long id;

    /**
    * 用户名
    */
    private String userName;

    /**
    * 昵称
    */
    private String nickName;
    /**k
    * 密码
    */
    private String password;

    /**
    * 账号状态（0正常 1停用）
    */
    private String status;

    /**
    * 邮箱
    */
    private String email;

    /**
    * 手机号
    */
    private String phoneNumber;

    /**
    * 用户类型（0管理员，1普通用户）
    */
    private String userType;

    /**
    * 创建时间
    */
    private Date createdTime;

    /**
    * 更新时间
    */
    private Date modifiedTime;

    /**
    * 删除标志（0代表未删除，1代表已删除）
    */
    private Integer delFlag;
}