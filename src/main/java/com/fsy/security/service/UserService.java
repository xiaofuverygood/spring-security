package com.fsy.security.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.fsy.security.pojo.entity.User;

/**
 * @Description TODO
 * @Author fsy
 * @Date 2024/6/26 15:02
 */
public interface UserService extends IService<User> {

      User getUserById(Integer id);
}
